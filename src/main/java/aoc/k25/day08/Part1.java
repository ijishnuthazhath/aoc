package aoc.k25.day08;

import aoc.util.Input;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day08/part");

        final int[] items = new int[lines.size()];
        for (int i = 0; i < items.length; i++) {
            items[i] = i;
        }

        List<List<Long>> mat = new ArrayList<>();
        for (final String line : lines) {
            final List<Long> eachLine = Input.longFromLine(line);
            mat.add(eachLine);
        }
        
        System.out.println(mat);

        final PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Double.compare(a.distance(), b.distance()));

        for (int i = 0; i < mat.size() - 1; i++) {
            for (int j = i + 1; j < mat.size(); j++) {
                pq.add(new Node(i, j,
                                Math.sqrt(Math.pow(mat.get(i).get(0) - mat.get(j).get(0), 2) +
                                        Math.pow(mat.get(i).get(1) - mat.get(j).get(1), 2) +
                                        Math.pow(mat.get(i).get(2) - mat.get(j).get(2), 2)
                                )
                        )
                );
            }
        }

        final Map<Integer, Long> map = new HashMap<>();
        int limit = 0;
        while (!pq.isEmpty() && limit < 1000) {
            final Node curr = pq.poll();
            System.out.println(lines.get(curr.node1) + "--" + lines.get(curr.node2) + " " + curr.distance);
            final int group2 = find(curr.node2, items);
            final boolean newConnection = union(curr.node1, curr.node2, items);
            final int group = find(curr.node1, items);
            if (newConnection) {
                map.put(group, map.getOrDefault(group, 1L) + map.getOrDefault(group2, 1L));
                // delete the group 2
                map.remove(group2);
            }

            limit++;
        }

        // remaining
        for (int i = 0; i < items.length; i++) {
            if (items[i] == i && !map.containsKey(i)) {
                map.put(i, map.getOrDefault(i, 0L) + 1);
            }
        }
        
        System.out.println(map);
        
        final List<Long> sortedValues = map.values().stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
        
        final int len = sortedValues.size();
        System.out.println(sortedValues.get(len - 1) * sortedValues.get(len - 2) * sortedValues.get(len - 3));
    }

    private record Node(int node1, int node2, double distance) {
    }

    private static int find(final int a, final int[] items) {
        if (items[a] == a) {
            return a;
        }

        return find(items[a], items);
    }

    private static boolean union(final int a, final int b, final int[] items) {
        final int groupA = find(a, items);
        final int groupB = find(b, items);

        if (groupA == groupB) {
            return false;
        }

        items[groupB] = groupA;
        return true;
    }
}
