package aoc.k25.day09;

import aoc.util.Input;

import java.util.List;

public class Part1 {
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day09/part");
        final long[][] mat = new long[lines.size()][lines.getFirst().length() - 1];

        for (int i = 0; i < lines.size(); i++) {
            final String[] parts = lines.get(i).split(",");
            mat[i][0] = Long.parseLong(parts[1]);
            mat[i][1] = Long.parseLong(parts[0]);
        }

//        print(mat);

        long max = 1;

        for (int i = 0; i < mat.length - 1; i++) {
            for (int j = i + 1; j < mat.length; j++) {
//                System.out.println("[" + mat[i][0] + "," + mat[i][1] + "] vs [" + mat[j][0] + "," + mat[j][1] + "]");
                if (mat[i][0] == mat[j][0]) {
                    max = Math.max(max, Math.abs(mat[i][1] - mat[j][1]) + 1);
                } else if (mat[i][1] == mat[j][1]) {
                    max = Math.max(max, Math.abs(mat[i][0] - mat[j][0]) + 1);
                } else {
                    max = Math.max(
                            max,
                            (Math.abs(mat[i][0] - mat[j][0]) + 1) * (Math.abs(mat[i][1] - mat[j][1]) + 1)
                    );
                }
//                System.out.println(max);
            }
        }
        
        System.out.println(max);
    }
}
