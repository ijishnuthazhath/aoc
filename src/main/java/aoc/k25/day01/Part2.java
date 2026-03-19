package aoc.k25.day01;

import aoc.util.Input;

import java.util.List;

public class Part2 {
    public static void main(final String... args) {
        final List<String> inputs = Input.lines("2k25/day01/part2/day02.txt");
        int max = 100;
        int pointer = 50;
//        int theCounter = 0;
        int times = 0;


        for (String input : inputs) {
            final String direction = input.substring(0, 1);
            final int value = Integer.parseInt(input.substring(1));

            if (direction.equals("L")) {
                int tempValue = pointer - value;

                // This is tricky, the idea is if when we move backwards, if we get a negative value, then we can count it as a cycle only if it croses zero but not when it starts from zero.
                // In case if it starts from zero, then we check and count if it starts from zero and croses zero again.
                // TODO: Maybe there is a better way to handle this.
                if (tempValue <= 0) {
                    if (pointer == 0 ) {
                        times += Math.abs(tempValue) / max;
                    } else {
                        times += (Math.abs(tempValue) + max) / max;
                    }
                }

                pointer = (max + ((pointer - value) % max))%max;
            } else {
                times += (pointer + value) / max;
                pointer = (pointer + value) % max;
            }

//            System.out.println(pointer);
//            if (pointer == 0) {
//                theCounter++;
//            }
        }

//        System.out.println(theCounter);
        System.out.println(times);
    }
}
