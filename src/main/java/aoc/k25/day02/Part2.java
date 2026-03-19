package aoc.k25.day02;

import aoc.util.Input;

import java.util.ArrayList;

public class Part2 {
    public static void main(final String... args) {
        final String [] ranges = Input.commaSeparatedValues("2k25/day02/part1");
//        System.out.println(Arrays.toString(ranges));

        long sum = 0;

        for (String range : ranges) {
            final String[] parts = range.split("-");
            final long min = Long.parseLong(parts[0]);
            final long max = Long.parseLong(parts[1]);

            for (long i=min; i<=max; i++) {
                final String theNumber = "" + i;
//                System.out.println(theNumber);

                if (theNumber.charAt(0) == '0') {
                    continue;
                }

                for (final int subLen: divisors(theNumber.length())) {
                    final String candidate = theNumber.substring(0, subLen);
//                    System.out.println("The candidate : " + candidate);

                    int start = 0;
                    int end = start + subLen;
                    boolean valid = true;
                    int counter = 0;
                    while (end <= theNumber.length()) {

                        final String piece = theNumber.substring(start, end);
                        if (!candidate.equals(piece)) {
                            valid = false;
                            break;
                        }

                        counter++;
                        start = end;
                        end = end + subLen;
                    }

                    if (valid && counter >= 2) {
//                        System.out.println("FOUND : " + i);
                        sum += i;
                        break;
                    }
                }

            }
        }

        System.out.println(sum);

    }

    private static ArrayList<Integer> divisors(final int len) {
        final ArrayList<Integer> result = new ArrayList<>();
        result.add(1);
        for (int i=2; i<=len/2; i++) {
            if (len % i == 0) {
                result.add(i);
            }
        }
        return result;
    }
}
