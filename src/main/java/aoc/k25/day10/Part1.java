package aoc.k25.day10;

import aoc.util.Input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Part1 {
    static int counter;
    public static void main(final String... args) {
        final List<String> lines = Input.lines("2k25/day10/part");

        final List<Machine> machines = new ArrayList<>();

        for (final String line : lines) {
            final String[] parts = line.split(" ");
            final String lightsStr = parts[0].substring(1, parts[0].length() - 1);

            final boolean[] lights = new boolean[lightsStr.length()+1];
            for (int i = 0; i < lightsStr.length(); i++) {
                if (lightsStr.charAt(i) == '#') {
                    lights[i] = true;
                }
            }

            final String[] buttonsParts = Arrays.copyOfRange(parts, 1, parts.length-1);
            final List<int[]> buttons = new ArrayList<>();
            
            for (final String buttonStr : buttonsParts) {
                final String[] clicks = buttonStr.substring(1, buttonStr.length() - 1).split(",");

                final int[] click = new int[clicks.length];
                for (int j = 0; j < clicks.length; j++) {
                    click[j] = Integer.parseInt(clicks[j]);
                }


                // duplicate 2 times
                buttons.add(click);
                buttons.add(click);
            }
            machines.add(new Machine(lights, buttons));
        }

        machines.forEach(System.out::println);

        int total = 0;
        for (final Machine machine : machines) {
            counter = Integer.MAX_VALUE;
            dfs(machine.lights, new boolean[machine.lights.length], 0, machine.buttons, new ArrayList<>());
            total += counter;
        }

        System.out.println(total); //419
    }


    private static void dfs(final boolean[] lights, final boolean[] state, final int i, List<int[]> buttons, List<int[]> trace) {
        
        if (isMatch(lights, state)) {
            counter = Math.min(counter, trace.size());
            return;
        }

        if (i >= buttons.size()) {
            return;
        }

        // apply clicks
        final boolean[] newState = Arrays.copyOf(state, state.length);
        final int[] clicks = buttons.get(i);
        for (final int click : clicks) {
            newState[click] = !newState[click];
        }

        trace.add(buttons.get(i));
        
        // include i
        dfs(lights, newState, i + 1, buttons, trace);

        trace.removeLast();
        
        // do not include i
        dfs(lights, state, i + 1, buttons, trace);
    }

    private static boolean isMatch(final boolean[] lights, final boolean[] state) {
        for (int i = 0; i < lights.length; i++) {
            if (lights[i] != state[i]) {
                return false;
            }
        }
        return true;
    }

    record Machine(boolean[] lights, List<int[]> buttons) {
        @Override
        public String toString() {
            return "Machine{" +
                    "lights=" + Arrays.toString(lights) +
                    ", buttons=" + buttons.stream().map(Arrays::toString).toList() +
                    '}';
        }
    }
}
