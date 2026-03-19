package aoc.k25.day09;

import aoc.util.Input;

import java.io.IOException;
import java.util.*;
import java.util.stream.Stream;

public class Part22 {
    public static void main(String[] args) throws IOException {
        final List<String> lines = Input.lines("2k25/day09/part");
        final long[][] mat = new long[lines.size()][2];
        final List<Point> points = new java.util.ArrayList<>();

        long minRow = Integer.MAX_VALUE;
        long maxRow = 0;
        long minCol = Integer.MAX_VALUE;
        long maxCol = 0;

        for (int i = 0; i < lines.size(); i++) {
            final String[] parts = lines.get(i).split(",");
            mat[i][0] = Long.parseLong(parts[0]);
            mat[i][1] = Long.parseLong(parts[1]);

            if (minRow > mat[i][1]) {
                minRow = mat[i][1];
            }

            if (maxRow < mat[i][1]) {
                maxRow = mat[i][1];
            }

            if (minCol > mat[i][0]) {
                minCol = mat[i][0];
            }

            if (maxCol < mat[i][0]) {
                maxCol = mat[i][0];
            }
        }

        System.out.println(minRow + " " + maxRow + " " + minCol + " " + maxCol);
//        System.out.println(Arrays.deepToString(mat));

        final Set<Point> bordersP = new HashSet<>();
        final Set<String> borders = new HashSet<>();
        for (int i = 0; i < mat.length; i++) {
            final long[] p1 = mat[i];
            final long[] p2 = mat[(i + 1) % mat.length];

            if (p1[0] == p2[0]) {
                long l = Math.min(p1[1], p2[1]);
                final long h = Math.max(p1[1], p2[1]);

                while (l <= h) {
//                    borders.add(p1[0] + "," + l);
                    bordersP.add(new Point(p1[0], l, Long.MAX_VALUE));
//                    points.add(new Point(p1[0], l, Long.MAX_VALUE));
                    l++;
                }
            } else {
                long l = Math.min(p1[0], p2[0]);
                final long h = Math.max(p1[0], p2[0]);

                while (l <= h) {
//                    borders.add(l + "," + p1[1]);
                    bordersP.add(new Point(l, p1[1], Long.MAX_VALUE));
//                    points.add(new Point(l, p1[1], Long.MAX_VALUE));
                    l++;
                }
            }
        }

//        print(borders, minRow, maxRow, minCol, maxCol);
        System.out.println(bordersP.size());

        final Map<String, Boolean> cache = new HashMap<>();
        final Map<Point, Boolean> cacheP = new HashMap<>();

        long max = 1;
        for (int i = 0; i < mat.length; i++) {
            for (int j = i + 1; j < mat.length; j++) {
                if (mat[i][0] == mat[j][0]) {
//                    System.out.println(mat[i][0] + "," + mat[j][0]);
                    max = Math.max(max, Math.abs(mat[i][1] - mat[j][1]) + 1);
                } else if (mat[i][1] == mat[j][1]) {
//                    System.out.println(mat[i][0] + "," + mat[j][0]);
                    max = Math.max(max, Math.abs(mat[i][0] - mat[j][0]) + 1);
                } else {

//                    final Long[] p1 = new Long[]{mat[i][0], mat[j][1]};
//                    final Long[] p2 = new Long[]{mat[j][0], mat[i][1]};

                    final Point p1 = new Point(mat[i][0], mat[j][1], Long.MAX_VALUE);
                    final Point p2 = new Point(mat[j][0], mat[i][1], Long.MAX_VALUE);

//                    System.out.println(mat[i][0] + "," + mat[i][1] + " to " + mat[j][0] + "," + mat[j][1]);

//                    if (!find(borders, new Long[]{minCol - 1, minRow - 1}, p1, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cache) &&
//                            !find(borders, new Long[]{minCol - 1, minRow - 1}, p2, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cache)) {
//                    if (!findPoint(bordersP, p1, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cacheP) &&
//                            !findPoint(bordersP, p2, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cacheP)) {
                    if (!getOut(bordersP, p1, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cacheP) &&
                            !getOut(bordersP, p2, minRow - 2, maxRow + 2, minCol - 2, maxCol + 2, cacheP)) {
//                        System.out.println("Found opposite");
                        max = Math.max(max,
                                (Math.abs(mat[i][0] - mat[j][0]) + 1) * (Math.abs(mat[i][1] - mat[j][1]) + 1)
                        );
                    }
                }
            }
        }

        System.out.println(max); //2147466570 // 4782896435 // 4782896435
    }

    static final long[][] dirs = new long[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private static boolean findPoint(final Set<Point> borders, final Point target, final long minRow, final long maxRow, final long minCol, final long maxCol, final Map<Point, Boolean> cache) {

//        System.out.println(target.c + "," + target.r);
        long counter = 0;

        if (cache.containsKey(target)) {
//            System.out.println("cache");
            return cache.get(target);
        }

        if (borders.contains(target)) {
            cache.put(target, false);
//            System.out.println("false border");
            return false;
        }

        final PriorityQueue<Point> open = new PriorityQueue<>(Comparator.comparingLong(o -> o.fScore));
        final Set<Point> closed = new HashSet<>();
        final Map<Point, Point> opened = new HashMap<>();

        final Map<Point, Long> gScore = new HashMap<>();

        final Long[] t = new Long[]{target.c, target.r};

        final List<Point> potentialStartPositions = List.of(
                new Point(minCol, minRow, getDistance(new Long[]{minCol, minRow}, t)),
                new Point(maxCol, minRow, getDistance(new Long[]{maxCol, minRow}, t)),
                new Point(minCol, maxRow, getDistance(new Long[]{minCol, maxRow}, t)),
                new Point(maxCol, maxRow, getDistance(new Long[]{maxCol, maxRow}, t))
        );

        final Point theStart = potentialStartPositions.stream()
                .min(Comparator.comparingLong(o -> o.fScore))
                .orElseThrow();

        open.add(theStart);
        opened.put(theStart, theStart);
        gScore.put(theStart, 0L);

        while (!open.isEmpty()) {
            final Point curr = open.poll();
//            System.out.println("[" + curr.c + "," + curr.r + "]");
            opened.remove(curr);
            closed.add(curr);

            if (curr.equals(target)) {
//                System.out.println("true found");
                cache.put(target, true);
                return true;
            }

            for (final long[] dir : dirs) {
                final Point neighbour = new Point(curr.c + dir[0], curr.r + dir[1], Long.MAX_VALUE);

                if (neighbour.r < minRow || neighbour.r > maxRow || neighbour.c < minCol || neighbour.c > maxCol || closed.contains(neighbour) || borders.contains(neighbour)) {
//                    System.out.println("hit the border==============");
                    continue;
                }

                neighbour.fScore = getDistance(neighbour, target);
                if (!opened.containsKey(neighbour)) {
                    open.add(neighbour);
                    opened.put(neighbour, neighbour);
                } else {
                    final Point existingN = opened.get(neighbour);
                    existingN.fScore = neighbour.fScore;
                }
            }
        }

        cache.put(target, false);
//        System.out.println("false no found");
        return false;
    }

    private static boolean getOut(final Set<Point> borders, final Point target, final long minRow, final long maxRow, final long minCol, final long maxCol, final Map<Point, Boolean> cache) {

//        System.out.println(target.c + "," + target.r);

        if (cache.containsKey(target)) {
//            System.out.println("cache");
            return cache.get(target);
        }

        if (borders.contains(target)) {
            cache.put(target, false);
//            System.out.println("false border");
            return false;
        }

        final PriorityQueue<Point> open = new PriorityQueue<>(Comparator.comparingLong(o -> o.fScore));
        final Set<Point> closed = new HashSet<>();
        final Map<Point, Point> opened = new HashMap<>();

        final Long[] t = new Long[]{target.c, target.r};

        open.add(target);
        opened.put(target, target);

        while (!open.isEmpty()) {
            final Point curr = open.poll();
//            System.out.println("[" + curr.c + "," + curr.r + "]");
            opened.remove(curr);
            closed.add(curr);

            if (curr.r < minRow || curr.r > maxRow || curr.c < minCol || curr.c > maxCol) {
//                System.out.println("true found");
                cache.put(target, true);
                return true;
            }

            for (final long[] dir : dirs) {
                final Point neighbour = new Point(curr.c + dir[0], curr.r + dir[1], Long.MAX_VALUE);

                if (closed.contains(neighbour) || borders.contains(neighbour)) {
//                    System.out.println("hit the border==============");
                    continue;
                }
                
                final Long[] neighCords = new Long[]{neighbour.c, neighbour.r};

                neighbour.fScore = Stream.of(
                        getDistance(new Long[]{minCol, minRow}, neighCords), 
                        getDistance(new Long[]{maxCol, minRow}, neighCords), 
                        getDistance(new Long[]{minCol, maxRow}, neighCords),
                        getDistance(new Long[]{maxCol, maxRow}, neighCords))
                        .min(Comparator.comparingLong(o -> 0)).get();
                
                if (!opened.containsKey(neighbour)) {
                    open.add(neighbour);
                    opened.put(neighbour, neighbour);
                } else {
                    final Point existingN = opened.get(neighbour);
                    existingN.fScore = neighbour.fScore;
                }
            }
        }

        cache.put(target, false);
//        System.out.println("false no found");
        return false;
    }

    private static boolean find(final Set<String> borders, final Long[] start, final Long[] target, final long minRow, final long maxRow, final long minCol, final long maxCol, final Map<String, Boolean> cache) {
        final String theTarget = target[0] + "," + target[1];
//        System.out.println(theTarget);

        if (cache.containsKey(theTarget)) {
            return cache.get(theTarget);
        }
//
        if (borders.contains(theTarget)) {
            cache.put(theTarget, false);
            return false;
        }

        final PriorityQueue<Long[]> open = new PriorityQueue<>(Comparator.comparingLong(o -> o[2]));
        final Set<String> closed = new HashSet<>();
        final Set<String> opened = new HashSet<>();

        final Map<String, Long> gScore = new HashMap<>();
//        final Map<String, Long> fScore = new HashMap<>();

        final String startKey = start[0] + "," + start[1];
        open.add(new Long[]{start[0], start[1], getDistance(target, start)});
        opened.add(startKey);
//        fScore.put(startKey, getDistance(target, start));
        gScore.put(startKey, 0L);

        while (!open.isEmpty()) {
            final Long[] curr = open.poll();
            final String currKey = curr[0] + "," + curr[1];

            closed.add(currKey);
            opened.remove(currKey);

            if (currKey.equals(theTarget)) {
                cache.put(theTarget, true);
                return true;
            }

            for (final long[] dir : dirs) {
                final long newCol = curr[0] + dir[0];
                final long newRow = curr[1] + dir[1];
                final String neighbourKey = newCol + "," + newRow;

                if (newRow < minRow || newRow > maxRow || newCol < minCol || newCol > maxCol || closed.contains(neighbourKey) || borders.contains(neighbourKey)) {
                    continue;
                }

                final long tentativeGScore = gScore.get(currKey) + 1;
                if (tentativeGScore < gScore.getOrDefault(neighbourKey, Long.MAX_VALUE)) {
                    gScore.put(neighbourKey, tentativeGScore);
//                    fScore.put(neighbourKey, tentativeGScore + getDistance(new Long[]{newCol, newRow}, target));

                    if (!opened.contains(neighbourKey)) {
                        open.add(new Long[]{newCol, newRow, tentativeGScore + getDistance(new Long[]{newCol, newRow}, target)});
                        opened.add(neighbourKey);
                    }
                }
            }
        }

        cache.put(theTarget, false);
        return false;
    }

//    private record Point(long c, long r, long fScore) {}

    private static class Point {
        long c;
        long r;
        long fScore;

        public Point(long c, long r, long fScore) {
            this.c = c;
            this.r = r;
            this.fScore = fScore;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.c, this.r);
        }

        @Override
        public String toString() {
            return this.c + "," + this.r;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return this.c == point.c && this.r == point.r;
        }
    }

    private static long getDistance(final Long[] p1, final Long[] p2) {
//        return (long) Math.sqrt(Math.pow(p1[0] - p2[0], 2) + Math.pow(p1[1] - p2[1], 2));
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }

    private static long getDistance(final Point p1, final Point p2) {
//        return (long) Math.sqrt(Math.pow(p1.c - p2.c, 2) + Math.pow(p1.c - p2.c, 2));
        return Math.abs(p1.c - p2.c) + Math.abs(p1.r - p2.r);
    }

    private static void print(final Set<String> borders, final long minRow, final long maxRow, final long minCol, final long maxCol) {
        for (long i = minRow - 2; i <= maxRow + 2; i++) {
            for (long j = minCol - 2; j <= maxCol + 2; j++) {
                if (borders.contains(j + "," + i)) {
                    System.out.print("#");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
