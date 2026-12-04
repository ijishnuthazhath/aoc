package aoc.k26.day01;

import aoc.util.Input;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Part1 {
    public static void main(final String... args) {
        final List<Integer> list = Input.ints(Input.lines("2k26/01/011/p1"));
        System.out.println(list);
        final Map<Integer, Integer> counter = new HashMap<>();

        for (final int n : list) {
            counter.put(n, counter.getOrDefault(n, 0) + 1);
        }

        System.out.println(counter);

        final PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));

        for (final Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            pq.offer(new int[] {entry.getKey(), entry.getValue()});

            if (pq.size() > 3) {
                pq.poll();
            }
        }

        int multi = 1;
        while (!pq.isEmpty()) {
            multi *= pq.poll()[0];
        }

        System.out.println(multi);
    }
}
