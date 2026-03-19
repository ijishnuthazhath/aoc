package aoc.k25.day11;

import aoc.util.Input;

import java.util.*;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day11/part");

        final Map<String, List<String>> adj = new HashMap<>();

        for (final String line : lines) {
            final String[] parts = line.split(" ");
            final String key = parts[0].substring(0, parts[0].length() - 1).trim();

            adj.put(key, new ArrayList<>());

            for (int i = 1; i < parts.length; i++) {
                if (!parts[i].isBlank()) {
                    adj.get(key).add(parts[i].trim());
                }
            }
        }
        
        
        System.out.println(adj);
        
        final int res = dfs(adj, "you", new HashSet<>());
        System.out.println(res);
    }
    
    private static int dfs(final Map<String, List<String>> adj, final String curr, final Set<String> visited) {
        if (curr.equals("out")) {
            return 1;
        }
        
        if (visited.contains(curr)) {
            return 0;
        }
        
        visited.add(curr);
        
        int count = 0;
        for (final String next : adj.get(curr)) {
            count += dfs(adj, next, visited);
        }

        visited.remove(curr);
        
        return count;
    }
}
