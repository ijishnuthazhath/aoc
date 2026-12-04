package aoc.k26.day02;

import aoc.util.Input;

import java.util.*;

public class Part2 {
    public static void main(final String... args) {
        final char[] program = Input.charArrayFromString("2k26/02/p1");

        long start = System.currentTimeMillis();

        final Map<Character, Integer> index = Map.of(
                'r', 0,
                'o', 1,
                'y', 2,
                'g', 3,
                'b', 4,
                'v', 5
        );

        int sum = 0;

        final Map<Character, Integer> counter = new HashMap<>();
        for (final char p : program) {
            counter.put(p, counter.getOrDefault(p, 0) + 1);
        }

        final Map<Character, Deque<Character>> prio = Map.of(
                'r', new ArrayDeque<>(List.of('r', 'v', 'b', 'g', 'y', 'o')),
                'o', new ArrayDeque<>(List.of('o', 'r', 'v', 'b', 'g', 'y')),
                'y', new ArrayDeque<>(List.of('y', 'o', 'r', 'v', 'b', 'g')),
                'g', new ArrayDeque<>(List.of('g', 'y', 'o', 'r', 'v', 'b')),
                'b', new ArrayDeque<>(List.of('b', 'g', 'y', 'o', 'r', 'v')),
                'v', new ArrayDeque<>(List.of('v', 'b', 'g', 'y', 'o', 'r'))
        );

        char current = 'r';
        while (!counter.isEmpty()) {

            while (!counter.containsKey(prio.get(current).peek())) {
                prio.get(current).pop();
            }

            final char priority = prio.get(current).pop();

            final int count = counter.get(priority);
            if (count - 1 == 0) {
                counter.remove(priority);
            } else {
                counter.put(priority, count - 1);
                prio.get(current).push(priority);
            }

            if (index.get(priority) > index.get(current)) {
                final int diff = index.get(priority) - index.get(current);
                sum += diff;
            } else {
                final int diff = 6 - (index.get(current) - index.get(priority));
                sum += diff;
            }

            current = priority;
        }


        System.out.println(sum);
        long end = System.currentTimeMillis();
        System.out.println(end - start);
    }
}
