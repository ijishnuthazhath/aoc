package aoc.k25.day12;

import aoc.util.Grid;
import aoc.util.Input;

import java.util.*;

public class Part1 {
    public static void main(final String... args) {
        final String lines = Input.raw("2k25/day12/test");
        final String[] inputs = lines.split("\n\n");

        // Parse all the present shapes :D
        List<boolean[][]> shapes = new ArrayList<>();
        for (int k = 0; k < inputs.length - 1; k++) {
            final String[] shapeLines = inputs[k].split("\n");

            final boolean[][] shape = new boolean[shapeLines.length - 1][shapeLines[1].length()];

            int idx = 0;
            for (int i = 1; i < shapeLines.length; i++) {
                final String line = shapeLines[i];
                for (int j = 0; j < line.length(); j++) {
                    if (line.charAt(j) == '#') {
                        shape[idx][j] = true;
                    }
                }
                idx++;
            }
            shapes.add(shape);
        }

//        shapes.forEach(Grid::printBooleanGrid);

        // Parse the tree botton region where the presents should fit.
        final List<Region> regions = new ArrayList<>();
        final String[] regionsMeta = inputs[inputs.length - 1].split("\n");

        for (final String region : regionsMeta) {
            final String[] parts = region.split(": ");

            final String[] sizeParts = parts[0].split("x");
            final int col = Integer.parseInt(sizeParts[0]);
            final int row = Integer.parseInt(sizeParts[1]);

            final boolean[][] grid = new boolean[row][col];
            final Map<Integer, Integer> shapeToCount = new HashMap<>();

            final String[] shapeCountParts = parts[1].split(" ");
            for (int i = 0; i < shapeCountParts.length; i++) {
                if (!shapeCountParts[i].equals("0")) {
                    shapeToCount.put(i, Integer.parseInt(shapeCountParts[i]));
                }
            }

            regions.add(new Region(grid, shapeToCount));
        }

//        regions.forEach(System.out::println);


        // Now do a dfs to find all possible combinations. :/


        final List<List<List<Boolean>>> shapesList = shapes.stream().map(shape -> {
            final List<List<Boolean>> res = new ArrayList<>();
            for (final boolean[] s : shape) {
                List<Boolean> arr = new ArrayList<>();
                for (final boolean b : s) {
                    arr.add(b);
                }
                res.add(arr);
            }
            return res;
        }).toList();

        int counter = 0;

        for (final Region region : regions) {
            final List<List<List<Boolean>>> allShapes = getAllShapes(shapesList, region.shapeToCount);
            System.out.println(allShapes.size());
            final boolean isTrue = dfs(allShapes, new ArrayList<>(), region.grid.length, region.grid[0].length, 0);

            if (isTrue) {
                counter++;
            }
        }

        System.out.println(counter);
    }

    private static boolean dfs(final List<List<List<Boolean>>> shapes, List<List<Boolean>> grid, final int maxR, final int maxC, int idx) {

        if (idx >= shapes.size()) {
            Grid.printBooleanGrid(grid);
            return true;
        }

        // if the merged grid is bigger than the region then return immedietly.
        if (!grid.isEmpty() && (grid.size() >= maxR + 1 || grid.getFirst().size() >= maxC)) {
            System.out.println(grid.size() + ", " + grid.getFirst().size());
            return false;
        }

        List<List<Boolean>> theShape = shapes.get(idx);

        if (grid.isEmpty()) {
            final List<List<Boolean>> merged = merge(grid, theShape, idx);
            return dfs(shapes, merged, maxR, maxC, idx + 1);
        }

        boolean anyValidPath = false;
        // rotate and check
        for (int i = 0; i < 4; i++) {
            final List<List<Boolean>> rotatedGrid = rotateRight(grid);
            for (int j = 0; j < 4; j++) {
                final List<List<Boolean>> rotatedShape = rotateRight(theShape);
                final List<List<Boolean>> merged = merge(rotatedGrid, rotatedShape, idx);
                anyValidPath = dfs(shapes, merged, maxR, maxC, idx + 1) || anyValidPath;
                theShape = rotatedShape;
            }
            grid = rotatedGrid;
        }

//         flip grid
        List<List<Boolean>> flippedGrid = flip(grid);

        //rotate and check
        for (int i = 0; i < 4; i++) {
            final List<List<Boolean>> rotatedGrid = rotateRight(flippedGrid);
            for (int j = 0; j < 4; j++) {
                final List<List<Boolean>> rotatedShape = rotateRight(theShape);
                final List<List<Boolean>> merged = merge(rotatedGrid, rotatedShape, idx);
                anyValidPath = dfs(shapes, merged, maxR, maxC, idx + 1) || anyValidPath;
                theShape = rotatedShape;
            }
            flippedGrid = rotatedGrid;
        }
//
        // flip shape
        List<List<Boolean>> flippedShape = flip(shapes.get(idx));

        //rotate and check
        for (int i = 0; i < 4; i++) {
            List<List<Boolean>> rotatedGrid = rotateRight(flippedGrid);
            for (int j = 0; j < 4; j++) {
                final List<List<Boolean>> rotatedShape = rotateRight(flippedShape);
                final List<List<Boolean>> merged = merge(rotatedGrid, rotatedShape, idx);
                anyValidPath = dfs(shapes, merged, maxR, maxC, idx + 1) || anyValidPath;
                flippedShape = rotatedShape;
            }
            flippedGrid = rotatedGrid;
        }
//        
        return anyValidPath;
    }

    private static List<List<Boolean>> merge(final List<List<Boolean>> grid, final List<List<Boolean>> shape, int idx) {

        // if the grid is empty that means its the first element, then just add it. Nothing to merge.
        final List<List<Boolean>> res = new ArrayList<>();
        if (grid.isEmpty()) {
            for (int i = 0; i < shape.size(); i++) {
                final List<Boolean> row = new ArrayList<>();
                for (int j = 0; j < shape.getFirst().size(); j++) {
                    row.add(shape.get(i).get(j));
                }
                res.add(row);
            }
            return res;
        }

//        final boolean[][] frame = new boolean[grid.length + shape.length + 1][grid[0].length + shape[0].length];
        for (int i = 0; i < grid.size(); i++) {
            final List<Boolean> row = new ArrayList<>();
            for (int j = 0; j < grid.getFirst().size(); j++) {
                row.add(grid.get(i).get(j));
            }
            res.add(row);
        }

        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid.getFirst().size(); j++) {
                // try to place the shape when we find an empty spot
                if (!res.get(i).get(j)) {
                    if (apply(res, shape, i, j)) {
//                        Grid.printBooleanGrid(frame); // found a place
                        return res;
                    }
                }
            }
        }


        return grid;
    }

    private static List<List<List<Boolean>>> getAllShapes(final List<List<List<Boolean>>> shapes, final Map<Integer, Integer> shapeToCount) {
        final List<List<List<Boolean>>> resultList = new ArrayList<>();

        shapeToCount.forEach((k, v) -> {
            final List<List<Boolean>> theShape = shapes.get(k);
            for (int i = 0; i < v; i++) {
                final List<List<Boolean>> row = new ArrayList<>();
                for (int j = 0; j < theShape.size(); j++) {
                    row.add(List.copyOf(theShape.get(j)));
                }
                resultList.add(row);
            }
        });

        return resultList;
    }

    private static boolean apply(final List<List<Boolean>> grid, final List<List<Boolean>> shape, final int r, final int c) {
//        if (r + shape.length > grid.length || c + shape[0].length > grid[0].length) {
////            System.out.println("Out of bounds");
//            return false;
//        }

        // guard
        for (int i = 0; i < shape.size(); i++) {
            System.out.println(grid.size());
            for (int j = 0; j < shape.getFirst().size(); j++) {
                if (!grid.get(r + i).isEmpty() && grid.get(r + i).get(c + j) && shape.get(i).get(j)) {
//                    System.out.println("Already placed");
                    return false; // cannot place here.
                }
            }
        }

        for (int i = 0; i < shape.size(); i++) {
            for (int j = 0; j < shape.getFirst().size(); j++) {
                if (shape.get(i).get(j)) {
                    grid.get(r + i).set(c + j, true);
                }
            }
        }

        return true;
    }

    private static void revert(final boolean[][] grid, final boolean[][] shape, final int r, final int c) {
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                if (shape[i][j]) {
                    grid[r + i][c + j] = false;
                }
            }
        }
    }

    private static List<List<Boolean>> rotateRight(final List<List<Boolean>> grid) {
        final List<List<Boolean>> rotated = new ArrayList<>();

        for (int i = 0; i < grid.getFirst().size(); i++) {
            final List<Boolean> row = new ArrayList<>();
            for (int j = grid.size() - 1; j >= 0; j--) {
                row.add(grid.get(j).get(i));
            }
            rotated.add(row);
        }

        return rotated;
    }

    private static List<List<Boolean>> flip(final List<List<Boolean>> grid) {
        final List<List<Boolean>> flipped = new ArrayList<>();

        for (int i = 0; i < grid.size(); i++) {
            final List<Boolean> row = new ArrayList<>();
            for (int j = 0; j < grid.getFirst().size(); j++) {
                row.add(flipped.get(i).get(j));
            }
            flipped.add(row);
        }

        int s = 0;
        int e = flipped.size() - 1;

        while (s < e) {

            for (int j = 0; j < flipped.getFirst().size(); j++) {
                if (flipped.get(s).get(j) != flipped.get(e).get(j)) {
                    boolean temp = flipped.get(s).get(j);
                    flipped.get(s).set(j, flipped.get(e).get(j));
                    flipped.get(e).set(j, temp);
                }
            }

            s++;
            e--;
        }
        return flipped;
    }

    public record Region(boolean[][] grid, Map<Integer, Integer> shapeToCount) {
        @Override
        public String toString() {
            return "Region{" +
                    "grid=" + Arrays.deepToString(grid) +
                    ", \n shapeToCount=" + shapeToCount +
                    '}';
        }
    }
}
