package aoc.k25.day04;

import aoc.util.Grid;
import aoc.util.Input;

public class Part1 {
    public static void main(final String... args) {
        final char[][] grid = Input.grid("2k25/day04/part1");

        final int [][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {-1, -1}, {-1, 1}, {1, 1}, {1, -1}};

        int counter = 0;

        for (int i=0; i<grid.length; i++) {
            for (int j=0; j<grid[0].length; j++) {
                if (grid[i][j] == '@') {
                    // check if we can lift it.
                    int rollCounter = 0;
                    for (final int [] dir: directions) {
                        int newR = i + dir[0];
                        int newC = j + dir[1];

                        if (Grid.inBounds(newR, newC, grid.length, grid[0].length) && grid[newR][newC] == '@') {
                            rollCounter++;
                        }
                    }

                    if(rollCounter < 4) {
                        counter++;
                    }
                }
            }
        }

        System.out.println(counter);
    }
}
