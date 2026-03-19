package aoc.k25.day05;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Part2 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day05/part1");

        final List<long[]> freshRanges = new ArrayList<>();
        int i = 0;
        while (i < lines.size()) {
            if (lines.get(i).isBlank()) {
                break;
            }

            final String [] parts = lines.get(i).split("-");
            freshRanges.add(new long[] {Long.parseLong(parts[0]), Long.parseLong(parts[1])});

            i++;
        }

        freshRanges.sort(Comparator.comparingLong(a -> a[0]));

        long total = 0;

        int j=0;
        while (j < freshRanges.size() - 1) {

            long start = freshRanges.get(j)[0];
            long end = freshRanges.get(j)[1];

            while (j < freshRanges.size() - 1 && end >= freshRanges.get(j + 1)[0]) {
                end = Math.max(freshRanges.get(j+1)[1], end);
                j++;
            }

            total += (end - start) + 1;

            j++;
        }

        if (j < freshRanges.size()) {
            total += (freshRanges.get(j)[1] - freshRanges.get(j)[0]) + 1;
        }

        System.out.println(total);
    }
}
