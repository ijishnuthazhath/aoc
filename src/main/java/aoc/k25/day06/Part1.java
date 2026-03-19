package aoc.k25.day06;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day06/part1");

        List<List<String>> mat = new ArrayList<>();
        for (final String line : lines) {
            final String [] parts = line.split(" ");
            final List<String> row = new ArrayList<>();
            for (final String part : parts) {
                if (!part.isBlank()) {
                    row.add(part.trim());
                }
            }
            mat.add(row);
        }

//        print(mat);


        final int last = mat.size() - 1;
        long [] nums = new long [mat.getFirst().size()];

        for (int i=0; i<mat.getFirst().size(); i++) {
            for (int j = 0; j<mat.size()-1; j++) {
                final String op = mat.get(last).get(i);
//                System.out.println(op);

                if (op.equals("+")) {
                    nums[i] += Long.parseLong(mat.get(j).get(i));
                } else {
                    if (nums[i] == 0) {
                        nums[i] = 1;
                    }
                    nums[i] *= Long.parseLong(mat.get(j).get(i));
                }
            }

//            System.out.println(Arrays.toString(nums));
        }

        System.out.println(Arrays.stream(nums).sum());
    }
}
