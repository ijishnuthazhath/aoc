package aoc.k25.day03;

import aoc.util.Input;

import java.util.List;

public class Part2 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day03/part1");
        long sum = 0;
        int len = 12;

        for (final String line : lines) {
            final StringBuilder digitBuilder = new StringBuilder();

            int fixedI = -1;

            for (int t=len; t>0; t--) {
                int left = fixedI;

                int i = line.length() - t;
                char curr = line.charAt(i);
                while (i > left) {

                    if (line.charAt(i) >= curr) {
                        curr = line.charAt(i);
                        fixedI = i;
                    }

                    i--;
                }

                digitBuilder.append(curr);
            }

//            System.out.println(digitBuilder);
            sum += (Long.parseLong(digitBuilder.toString()));
        }

        System.out.println(sum);
    }
}
