package aoc.k25.day03;

import aoc.util.Input;

import java.util.List;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day03/part1");
        int sum = 0;

        for (final String line : lines) {
            // find the first digit.
            char first = line.charAt(0);
            int firstDigitPos = 0;
            for (int i=1;i<line.length()-1; i++) {
                if (line.charAt(i) > first) {
                    first = line.charAt(i);
                    firstDigitPos = i;
                }
            }

            char second = line.charAt(line.length() - 1);
            for (int j=line.length()-2; j>firstDigitPos; j--) {
                if (line.charAt(j) > second) {
                    second = line.charAt(j);
                }
            }

//            System.out.println(first + "" + second);
            sum += (Integer.parseInt(first + "" + second));
        }

        System.out.println(sum);
    }
}
