package aoc.k25.day10;

import aoc.util.Input;
import com.google.ortools.Loader;
import com.google.ortools.sat.*;

import java.util.*;

/**
 * We can create a liner equation to represent the problem. Use a linear equation solver to solve it.
 * CP STAT
 */
public class Part2 {

    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day10/test");

        final List<Machine> machines = new ArrayList<>();

        for (final String line : lines) {

            // Lights
            final String[] parts = line.split(" ");
            final String lightsStr = parts[0].substring(1, parts[0].length() - 1);

            final boolean[] lights = new boolean[lightsStr.length() + 1];
            for (int i = 0; i < lightsStr.length(); i++) {
                if (lightsStr.charAt(i) == '#') {
                    lights[i] = true;
                }
            }


            // Joltages
            final String joltagesStr = parts[parts.length - 1];
            final String[] joltageParts = joltagesStr.substring(1, joltagesStr.length() - 1).split(",");
            final int[] joltages = new int[joltageParts.length];
            for (int i = 0; i < joltageParts.length; i++) {
                joltages[i] = Integer.parseInt(joltageParts[i]);
            }
            
            

            // Buttons
            final String[] buttonsParts = Arrays.copyOfRange(parts, 1, parts.length - 1);
            final List<int[]> buttons = new ArrayList<>();

            for (final String buttonStr : buttonsParts) {
                final String[] clicks = buttonStr.substring(1, buttonStr.length() - 1).split(",");

                final int[] click = new int[clicks.length];
                for (int j = 0; j < clicks.length; j++) {
                    click[j] = Integer.parseInt(clicks[j]);
                }
                
                buttons.add(click);
            }
            machines.add(new Machine(lights, buttons, joltages));
        }

        machines.forEach(System.out::println);
        
        double total = 0;
        for (final Machine machine : machines) {
            total += solver(machine.joltages, machine.buttons);
        }

        System.out.println(total); //18369
    }
    
    
    // using google-or tools for solving linear equations
    private static double solver(final int[] joltages, final List<int[]> buttons) {
        Loader.loadNativeLibraries();

        CpModel model = new CpModel();
        
        int nOps = buttons.size();
        IntVar[] x = new IntVar[nOps];
        
        // x[j] = times operation j is used
        for (int j=0; j<nOps; j++) {
            x[j] = model.newIntVar(0, 1000, "x_" + j);
        }
        
        
        // Contraints: each index must be reduced exactly joltages[i] times
        for (int i=0; i<joltages.length; i++) {
            LinearExprBuilder expr = LinearExpr.newBuilder();
            for (int j=0; j<nOps; j++) {
                for (int idx : buttons.get(j)) {
                    if (idx == i) {
                        expr.add(x[j]);
                    }
                }
            }
            model.addEquality(expr.build(), joltages[i]);
        }
        
//        System.out.println();
        
        // Objective: minimise total steps
        model.minimize(LinearExpr.sum(x));

        CpSolver solver = new CpSolver();
        CpSolverStatus status = solver.solve(model);
        
        if (status == CpSolverStatus.OPTIMAL) {
            for (int i=0; i<nOps; i++) {
                System.out.println("operation " + i + "usee " + solver.value(x[i]));
            }
            System.out.println(solver.objectiveValue());
            return solver.objectiveValue();
        }
        
        return 0;
    }

    record Machine(boolean[] lights, List<int[]> buttons, int[] joltages) {
        @Override
        public String toString() {
            return "Machine{" +
                    "lights=" + Arrays.toString(lights) +
                    ", buttons=" + buttons.stream().map(Arrays::toString).toList() +
                    ", joltages=" + Arrays.toString(joltages) +
                    '}';
        }
    }
}
