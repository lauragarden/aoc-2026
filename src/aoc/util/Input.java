package aoc.util;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/** Parsing helpers for puzzle input. */
public final class Input {
    private static final Pattern NUMBER = Pattern.compile("-?\\d+");

    private Input() {}

    /** Input split into lines. */
    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    /** Input split into blocks separated by blank lines. */
    public static List<String> blocks(String input) {
        return Arrays.asList(input.split("\\R\\R"));
    }

    /** All integers in a string, e.g. "x=3, y=-7" -> [3, -7]. */
    public static int[] ints(String s) {
        return NUMBER.matcher(s).results().mapToInt(m -> Integer.parseInt(m.group())).toArray();
    }

    /** All integers in a string, as longs (use when numbers get big). */
    public static long[] longs(String s) {
        return NUMBER.matcher(s).results().mapToLong(m -> Long.parseLong(m.group())).toArray();
    }

    /** Every line parsed with {@link #ints(String)}. */
    public static List<int[]> intsPerLine(String input) {
        return input.lines().map(Input::ints).toList();
    }

    /** Input as a character grid. */
    public static Grid grid(String input) {
        return new Grid(input);
    }
}
