package aoc.k25.day08;

import aoc.util.Input;

import java.util.*;

public class Part2 {
    final static Map<Integer, Long> map = new HashMap<>();
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day08/part");

        final int[] parents = new int[lines.size()];
        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }

        List<List<Long>> mat = new ArrayList<>();
        for (final String line : lines) {
            final List<Long> eachLine = Input.longFromLine(line);
            mat.add(eachLine);
        }

        final PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(Node::distance));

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
        
        for (int i = 0; i < parents.length; i++) {
            map.put(i, 1L);
        }
        
        while (!pq.isEmpty()) {
            final Node curr = pq.poll();
            final int group2 = find(curr.node2, parents);
            final int group = find(curr.node1, parents);
            final boolean newConnection = union(curr.node1, curr.node2, parents);
            if (newConnection) {
                if (map.size() == 2) {
                    System.out.println(mat.get(curr.node1).getFirst() * mat.get(curr.node2).getFirst()); //8520040659
                    break;
                }

                map.put(group, map.getOrDefault(group, 1L) + map.getOrDefault(group2, 1L));
                map.remove(group2);
            }
        }
    }

    private record Node(int node1, int node2, double distance) {
    }

    private static int find(final int a, final int[] parents) {
        if (parents[a] == a) {
            return a;
        }

        return find(parents[a], parents);
    }

    private static boolean union(final int a, final int b, final int[] parents) {
        final int groupA = find(a, parents);
        final int groupB = find(b, parents);

        if (groupA == groupB) {
            return false;
        }

        parents[groupB] = groupA;
        return true;
    }
}
