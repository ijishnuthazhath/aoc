package aoc.k25.day11;

import aoc.util.Input;

import java.util.*;

public class Part2 {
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
        
        final long svr_to_dac = dfs("dac", adj, "svr", new HashSet<>(), new HashMap<>(), Set.of("out", "fft"));
        final long dac_to_fft = dfs("fft", adj, "dac", new HashSet<>(), new HashMap<>(), Set.of("svr", "out"));
        final long fft_to_out = dfs("out", adj, "fft", new HashSet<>(), new HashMap<>(), Set.of("svr", "dac"));
        
        
        
        final long svr_to_fft = dfs("fft", adj, "svr", new HashSet<>(), new HashMap<>(), Set.of("out", "dac"));
        final long fft_to_dac = dfs("dac", adj, "fft", new HashSet<>(), new HashMap<>(), Set.of("out", "svr"));
        final long dac_to_out = dfs("out", adj, "dac", new HashSet<>(), new HashMap<>(), Set.of("fft", "svr"));
        
        System.out.println((svr_to_dac * dac_to_fft * fft_to_out) + (svr_to_fft * fft_to_dac * dac_to_out)); //306594217920240
    }

    private static long dfs(final String end, final Map<String, List<String>> adj, final String curr, final Set<String> visited, Map<String, Long> cache, Set<String> excludes) {
        if (curr.equals(end)) {
            return 1;
        }

        if (visited.contains(curr)) {
            return 0;
        }

        if (cache.containsKey(curr)) {
            return cache.get(curr);
        }

        visited.add(curr);

        long count = 0;
        for (final String next : adj.get(curr)) {
            if (excludes.contains(next)) {
                continue;
            }
            count += dfs(end, adj, next, visited, cache, excludes);
        }

        visited.remove(curr);
        cache.put(curr, count);

        return count;
    }
}
