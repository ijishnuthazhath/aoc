package aoc.k26.day03;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Part01 {
    public static void main(final String... args) {
        final char[][] grid = Input.grid("2k26/03/p1");

        Input.printCharGrid(grid);

        final int n = grid.length;
        final int m = grid[0].length;

        int counter = 0;
        for (int i = 0; i < n; i++) {
            final List<int[]> points = new ArrayList<>();

            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '#') {
                    points.forEach(l -> System.out.println(Arrays.toString(l)));
                    for (final int[] point : points) {
                        final int distance = Math.abs(point[1] - j);
                        System.out.println("distance > " + distance + " [ " + i + ", " + j + " ]");

                        final int r1 = i + distance;
//                        final int r2 = i + distance;

                        System.out.println("r1 >> " + r1);


                        if (r1 < n && grid[r1][point[1]] == '#' && grid[r1][j] == '#') {
                            counter++;
                        }
                    }

                    points.add(new int[]{i, j});
                }
            }
        }

        System.out.println(counter);
    }
}
