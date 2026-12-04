package aoc.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Input {
    public static List<String> lines(String path) {
        try {
            return Files.readAllLines(Path.of("src/main/resources/" + path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static char[] charArrayFromString(final String path) {
        final String line = lines(path).getFirst();
        return line.toCharArray();
    }

    public static char[][] grid(final String path) {
        final var lines = lines(path);

        final var rows = lines.size();
        final var cols = lines.getFirst().length();

        final char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = lines.get(i).charAt(j);
            }
        }
        return grid;
    }

    public static String raw(String path) {
        try {
            return Files.readString(Path.of("src/main/resources/" + path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Integer> ints(List<String> lines) {
        return lines.stream().map(Integer::parseInt).toList();
    }

    public static List<Long> longs(List<String> lines) {
        return lines.stream().map(Long::parseLong).toList();
    }

    public static List<Long> longFromLine(final String line) {
        return Arrays.stream(line.split(",")).map(Long::parseLong).toList();
    }

    public static String[] commaSeparatedValues(final String path) {
        final String theContent = raw("src/main/resources/" + path);
        return theContent.split(",");
    }

    public static void printCharGrid(final char[][] grid) {
        for (char[] chars : grid) {
            System.out.println(Arrays.toString(chars));
        }
    }
}
