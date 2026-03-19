package aoc.k25.day05;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.List;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day05/part1");
        System.out.println(lines);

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

        final List<Long> ingredients = new ArrayList<>();
        for (int k=i+1; k<lines.size(); k++) {
            ingredients.add(Long.parseLong(lines.get(k)));
        }

        int counter = 0;
        for (final long in : ingredients) {
            for (final long[] r : freshRanges) {
                if (in >= r[0] && in <= r[1]) {
                    counter++;
                    break;
                }
            }
        }

        System.out.println(counter);

    }
}
