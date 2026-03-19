package aoc.k25.day06;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.List;

public class Part2 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day06/part1");
//        System.out.println(lines);

        final int len = lines.getFirst().length();
        long total = 0;
        List<Long> currs = new ArrayList<>();

        for (int i = len-1; i >= 0; i--) {
            final StringBuilder theNum = new StringBuilder();

            for (int j = 0; j < lines.size() - 1; j++) {
                if (lines.get(j).charAt(i) != ' ') {
                    theNum.append(lines.get(j).charAt(i));
                }
            }

            if (!theNum.isEmpty()) {
                currs.add(Long.parseLong(theNum.toString()));
            }

            char op = lines.getLast().charAt(i);

            if (op != ' ') {
                System.out.println(currs + " " + op);
                if (op == '+') {
                    long temp = 0;
                    for (final long curr : currs) {
                        temp += curr;
                    }
                    total += temp;
                } else if (op == '*') {
                    long temp = 1;
                    for (final long curr : currs) {
                        temp *= curr;
                    }
                    total += temp;
                } else {
                    System.out.println("WRONG " + op);
                }
                
                currs = new ArrayList<>();
            }
        }

        System.out.println(total);
    }
}
