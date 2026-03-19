package aoc.k25.day09;

import aoc.util.Input;

import java.util.*;

public class Part2 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day09/part");
        final long[][] mat = new long[lines.size()][lines.getFirst().length() - 1];

        long maxC = 0;
        long maxR = 0;
        long minR = Integer.MAX_VALUE;
        long minC = Integer.MAX_VALUE;

        for (int i = 0; i < lines.size(); i++) {
            final String[] parts = lines.get(i).split(",");
            mat[i][0] = Long.parseLong(parts[0]);
            mat[i][1] = Long.parseLong(parts[1]);

            if (maxC < mat[i][0]) {
                maxC = mat[i][0];
            }

            if (maxR < mat[i][1]) {
                maxR = mat[i][1];
            }

            if (minR > mat[i][1]) {
                minR = mat[i][1];
            }

            if (minC > mat[i][0]) {
                minC = mat[i][0];
            }
        }

        final Set<String> borders = new HashSet<>();
        Stack<Edge> stack = new Stack<>();

//        Set<String> checkEdgeDuplication = new HashSet<>();

        final int len = mat.length;
        for (int i = 0; i < mat.length; i++) {
            final long[] start = mat[i];
            final long[] end = mat[(i + 1) % len];


//            var s1 = String.format("%d,%d,%d,%d", start[0], start[1], end[0], end[1]);
//            var s2 = String.format("%d,%d,%d,%d", end[0], end[1], start[0], start[1]);
//            
//            if (checkEdgeDuplication.contains(s1) || checkEdgeDuplication.contains(s2)) {
//                System.out.println("Backtracking edge!");
//            }

//            checkEdgeDuplication.add(s1);
//            checkEdgeDuplication.add(s2);


            // column are same
            if (start[0] == end[0]) {
                long pos1 = Math.min(start[1], end[1]);
                long pos2 = Math.max(start[1], end[1]);

                if (!stack.isEmpty() && stack.peek().p2[1] == start[1] && stack.peek().p2[0] == start[0]) {
                    Edge e1 = stack.pop();
                    stack.push(new Edge(e1.p1, end));
                } else {
                    stack.push(new Edge(start, end));
                }

                while (pos1 <= pos2) {
                    borders.add(start[0] + "," + pos1);
                    pos1++;
                }
            } else {
                long pos1 = Math.min(start[0], end[0]);
                long pos2 = Math.max(start[0], end[0]);
                while (pos1 <= pos2) {
                    borders.add(pos1 + "," + start[1]);
                    pos1++;
                }
            }
        }

        List<Edge> verticalCols = stack.stream()
//                .sorted(Comparator.comparingLong(edge -> edge.p1[0]))
                .toList();
//        System.out.println(stack.size());
//        verticalCols.forEach(edge -> System.out.println("[" + edge.p1[0] + "," + edge.p1[1] + "] -> [" + edge.p2[0] + "," + edge.p2[1] + "]"));


        long max = 1;

        for (int i = 0; i < mat.length - 1; i++) {
            for (int j = i + 1; j < mat.length; j++) {
                if (mat[i][0] == mat[j][0]) {
                    max = Math.max(max, Math.abs(mat[i][1] - mat[j][1]) + 1);
                } else if (mat[i][1] == mat[j][1]) {
                    max = Math.max(max, Math.abs(mat[i][0] - mat[j][0]) + 1);
                } else {
                    long[] p1 = {mat[i][0], mat[j][1]};
                    long[] p2 = {mat[j][0], mat[i][1]};

                    // Okay, this can be improved. But I'm lazy. Essentially for some rectangles do not fit entirely inside the borders. 
                    // So I am doing here is to find all the points in the edges and then checking whether each edge is inside the border. 
                    // This is bad, runs for minutes. I think we can do the similar logic with edges instead of points. That should work
                    final List<long[]> corners = Arrays.asList(p1, new long[]{mat[i][0], mat[i][1]}, p2, new long[]{mat[j][0], mat[j][1]});
                    final List<long[]> allPointsOfTheRectangle = new ArrayList<>();

                    for (int p = 0; p < corners.size(); p++) {
                        final long[] idx1 = corners.get(p);
                        final long[] idx2 = corners.get((p + 1) % corners.size());

                        if (idx1[0] == idx2[0]) {
                            long pos1 = Math.min(idx1[1], idx2[1]);
                            final long pos2 = Math.max(idx1[1], idx2[1]);

                            while (pos1 <= pos2) {
                                allPointsOfTheRectangle.add(new long[]{idx1[0], pos1});
                                pos1++;
                            }
                        } else {
                            long pos1 = Math.min(idx1[0], idx2[0]);
                            final long pos2 = Math.max(idx1[0], idx2[0]);

                            while (pos1 <= pos2) {
                                allPointsOfTheRectangle.add(new long[]{pos1, idx1[1]});
                                pos1++;
                            }
                        }
                    }

                    boolean isValid = true;
                    for (final long[] point : allPointsOfTheRectangle) {
                        if (!castRay(verticalCols, point, borders)) {
                            isValid = false;
                            break;
                        }
                    }

                    if (isValid) {
                        max = Math.max(
                                max,
                                (Math.abs(mat[i][0] - mat[j][0]) + 1) * (Math.abs(mat[i][1] - mat[j][1]) + 1)
                        );
                    }
                }
            }
        }

        System.out.println(max); //1540060480
    }

    private static boolean castRay(final List<Edge> columns, final long[] point, final Set<String> borders) {
        final String pointKey = point[0] + "," + point[1];
        if (borders.contains(pointKey)) {
//            System.out.println("Border: " + pointKey);
            return true;
        }

        boolean isInside = false;
        int counter = 0;

        for (final Edge column : columns) {
            final long[] start = column.p1;
            final long[] end = column.p2;

            // column are same
            if (start[0] == end[0]) {

                long pos1 = Math.min(start[1], end[1]);
                long pos2 = Math.max(start[1], end[1]);

                if (pos1 <= point[1] && point[1] < pos2 && point[0] < start[0]) {
                    counter++;
                    isInside = !isInside;
                }
            }
        }

        return counter % 2 == 1;
    }

    record Edge(long[] p1, long[] p2) {
    }
}
