package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.util.*;

/** https://adventofcode.com/2026/day/1 */
public class Day01 implements Day {

    @Override
    public Object part1(String input) {
        HashMap<String, Integer> counts = countLines(input);

        // most common first
        List<String> numbers = new ArrayList<>(counts.keySet());
        numbers.sort((a, b) -> counts.get(b) - counts.get(a));

        return multiplyFirstThree(numbers);
    }

    @Override
    public Object part2(String input) {
        HashMap<String, Integer> counts = countLines(input);

        // least common first
        List<String> numbers = new ArrayList<>(counts.keySet());
        numbers.sort((a, b) -> counts.get(a) - counts.get(b));

        return multiplyFirstThree(numbers);
    }

    private HashMap<String, Integer> countLines(String input) {
        HashMap<String, Integer> counts = new HashMap<>();
        for (String line : Input.lines(input)) {
            if (counts.containsKey(line)) {
                counts.put(line, counts.get(line) + 1);
            } else {
                counts.put(line, 1);
            }
        }
        return counts;
    }

    private long multiplyFirstThree(List<String> numbers) {
        long product = 1;
        for (int i = 0; i < 3; i++) {
            product *= Long.parseLong(numbers.get(i).trim());
        }
        return product;
    }
}
