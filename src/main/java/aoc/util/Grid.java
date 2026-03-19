package aoc.util;

import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Map;

import aoc.util.Point;

public class Grid {

    public static void print(char[][] grid) {
        for (char[] chars : grid) {
            System.out.println(new String(chars));
        }
    }

    public static void print(long[][] grid) {
        for (long[] nums : grid) {
            System.out.println(Arrays.toString(nums));
        }
    }

    public static void print(List<List<String>> grid) {
        for (final List<String> row : grid) {
            System.out.println(row);
        }
    }

    public static void printCharGrid(List<List<Character>> grid) {
        for (final List<Character> row : grid) {
            for (Character character : row) {
                System.out.print(character);
            }
            System.out.println();
        }
    }

    public static void printBooleanGrid(final boolean[][] grid) {
        for (final boolean[] row : grid) {
            for (final boolean cell : row) {
                System.out.print(cell ? "#" : ".");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printBooleanGrid(final char[][] grid) {
        for (final char[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }

    public static void printBooleanGrid(final List<List<Boolean>> grid) {
        for (final List<Boolean> row : grid) {
            for (final boolean cell : row) {
                System.out.print(cell ? "#" : ".");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printByteGrid(final byte[][] grid) {
        for (final byte[] row : grid) {
            for (final byte cell : row) {
                System.out.print(cell == 1 ? "#" : ".");
            }
            System.out.println();
        }
    }

    public static List<Point> neighbors4(Point p) {
        return List.of(
                new Point(p.x() + 1, p.y()),
                new Point(p.x() - 1, p.y()),
                new Point(p.x(), p.y() + 1),
                new Point(p.x(), p.y() - 1)
        );
    }

    public static boolean inBounds(int newR, int newC, int row, int col) {
        return newR >= 0 && newR < row && newC >= 0 && newC < col;
    }

    public static int getBitLocation(final int x, final int y, final int width) {
        return y * width + x;
    }

    public static void printBitGrid(final BitSet grid, final int width) {
        for (int i = 0; i < grid.size(); i++) {
            if (i % width == 0) {
                System.out.println();
            }
            System.out.print(grid.get(i) ? "#" : ".");
        }
    }

    public static void printBitGrid(final Map<Integer, BitSet> grid) {
        for (final BitSet row : grid.values()) {
            for (int i = 0; i < row.size(); i++) {
                System.out.print(row.get(i) ? "#" : ".");
            }
            System.out.println();
        }
    }

    public static void printBitGrid(final BitSet columns, final BitSet rows) {
        for (int c = 0; c < columns.size(); c++) {
            for (int r = 0; r < rows.size(); r++) {
                System.out.print(rows.get(r) && columns.get(c) ? "#" : ".");
            }
            System.out.println();
        }
    }
}
