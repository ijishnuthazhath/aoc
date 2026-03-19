package aoc.k25.day07;

import aoc.util.Input;

import java.util.Arrays;

public class Part2 {
    static long [][] dp;
    public static void main(final String... args) {
        long start = System.currentTimeMillis();

        final char[][] grid = Input.grid("2k25/day07/part");
        dp = new long[grid.length][grid[0].length];
        
        for (long [] d : dp) {
            Arrays.fill(d, -1);
        }
        
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'S') {
                    System.out.println(dfs(grid, i, j)); // 20571740188555
                    break;
                }
            }
        }
        
        System.out.println("Time: " + (System.currentTimeMillis() - start) + " ms");
    }

    private static long dfs(final char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length) {
            return 1;
        }
        
        if (dp[r][c] != -1) {
            return dp[r][c];
        }

        long paths = 0;
        if (grid[r][c] == '^') {
            paths = dfs(grid, r, c + 1) + dfs(grid, r, c - 1);
        } else {
            paths = dfs(grid, r + 1, c);
        }
        
        dp[r][c] = paths;
        return dp[r][c];
    }
}
