package aoc.k26.day02;

import aoc.util.Input;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Part1 {
    public static void main(final String... args) {
        final char[] program = Input.charArrayFromString("2k26/02/p1");

        final char [] order = new char[] {'r', 'o', 'y', 'g', 'b', 'v'};
        final Map<Character, Integer> index = Map.of(
               'r', 0,
               'o', 1,
                'y', 2,
                'g', 3,
                'b', 4,
                'v', 5
        );

        int idx = 0;
        int sum = 0;

        for (final char p : program) {
            if (index.get(p) > index.get(order[idx % 6])) {
                final int diff = index.get(p) - index.get(order[idx % 6]);
                sum += diff;
                idx += (diff % 6);
            } else {
                final int diff = 6 - Math.abs((idx % 6) - index.get(p));
                sum += diff;
                idx += (diff % 6);
            }
        }

        System.out.println(sum);
    }
}
