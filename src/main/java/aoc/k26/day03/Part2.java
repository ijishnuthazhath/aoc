package aoc.k26.day03;

import aoc.util.Input;

import java.util.*;

public class Part2 {

    public static void main(final String... args) {
        final char[][] grid = Input.grid("2k26/03/p1");

        final long start = System.currentTimeMillis();

        final int n = grid.length;
        final int m = grid[0].length;

        int counter = 0;

        final List<int[]> points = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '#') {
                    points.add(new int[]{i, j});
                }
            }
        }

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                final int[] p1 = points.get(i);
                final int[] p2 = points.get(j);

                final long distance = distance(p1, p2);

                // find a point where distance (p1, point) == distance
                int pointCount = 0;
                for (int l = j + 1; l < points.size(); l++) {
                    final int[] p3 = points.get(l);

                    if (distance(p1, p3) == distance && distance(p2, p3) == 2 * distance) {
                        pointCount++;
                    }
                }


                for (int l = j + 1; l < points.size(); l++) {
                    final int[] p4 = points.get(l);

                    if (distance(p2, p4) == distance && distance(p1, p4) == 2 * distance) {
                        pointCount++;
                    }
                }

                if (pointCount == 2) {
                    counter++;
                }
            }
        }

        System.out.println(counter);
        System.out.println(System.currentTimeMillis() - start);
    }

    private static long distance(final int[] p1, final int[] p2) {
        long dx = p1[0] - p2[0];
        long dy = p1[1] - p2[1];
        return dx * dx + dy * dy;
    }
}
