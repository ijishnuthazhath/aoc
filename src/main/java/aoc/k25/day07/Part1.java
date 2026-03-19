package aoc.k25.day07;

import aoc.util.Input;

public class Part1 {
    public static void main(final String... args) {
        final char[][] grid = Input.grid("2k25/day07/part");

        final boolean[][] counted = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'S') {
                    System.out.println(dfs(grid, i, j, counted)); // 1590
                    break;
                }
            }
        }
    }

    private static int dfs(final char[][] grid, int r, int c, final boolean[][] counted) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || counted[r][c]) {
            return 0;
        }
        
        counted[r][c] = true;

        if (grid[r][c] == '^') {
            return dfs(grid, r, c + 1, counted) + dfs(grid, r, c - 1, counted) + 1;
        } else {
            grid[r][c] = '|';
            return dfs(grid, r + 1, c, counted);
        }
    }
}
