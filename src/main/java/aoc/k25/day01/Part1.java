package aoc.k25.day01;

import aoc.util.Input;

import java.util.List;

public class Part1 {
    public static void main(final String... args) {
        final List<String> inputs = Input.lines("2k25/day01/part1/day01.txt");
        int max = 100;
        int pointer = 50;
        int theCounter = 0;

        for (String input : inputs) {
            final String direction = input.substring(0, 1);
            final int value = Integer.parseInt(input.substring(1));

            if (direction.equals("L")) {
                pointer = (max + ((pointer - value) % max))%max;
            } else {
                pointer = (pointer + value) % max;
            }

            if (pointer == 0) {
                theCounter++;
            }
        }

        System.out.println(theCounter);
    }
}
