package aoc.k25.day02;

import aoc.util.Input;

public class Part1 {
    public static void main(final String... args) {
        final String [] ranges = Input.commaSeparatedValues("2k25/day02/part1");
        long sum = 0;

        for (String range : ranges) {
            final String[] parts = range.split("-");
            final long min = Long.parseLong(parts[0]);
            final long max = Long.parseLong(parts[1]);

            for (long i=min; i<=max; i++) {
                final String theNumber = "" + i;

                final int start = 0;
                final int end = theNumber.length() / 2;

                if (theNumber.charAt(0) == '0') {
                    continue;
                }

                if (theNumber.substring(start, end).equals(theNumber.substring(end))) {
                    sum += i;
                }
            }
        }

        System.out.println(sum);

    }
}
