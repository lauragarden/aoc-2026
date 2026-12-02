package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.util.*;
import java.util.stream.*;

/** https://adventofcode.com/2026/day/2 */
public class Day02 implements Day {

    @Override
    public Object part1(String input) {
        String colors = "roygbv";
        input = input.strip();

        int current = 0;
        long total = 0;

        for (char letter : input.toCharArray()) {
            do {
                current++;
                if (current == 6) {
                    current = 0;
                }
                total++;
            } while (colors.charAt(current) != letter);
        }
        return total;
    }

    @Override
    public Object part2(String input) {
        String colors = "roygbv";
        input = input.strip();

        int[] counts = new int[6];
        for(char letter : input.toCharArray()) {
            int index = colors.indexOf(letter);
            counts[index]++;
        }

        int current = 0;
        long total = 0;

        for (int step = 0; step < input.length(); step++) {
            for (int d = 6; d >= 1; d--) {
                int target = (current + d) % 6;
                if (counts[target] > 0) {
                    total += d;
                    counts[target]--;
                    current = target;
                    break;
                }
            }
        }
        return total;
    }
}
