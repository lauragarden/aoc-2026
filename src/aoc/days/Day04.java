package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.util.*;
import java.util.stream.*;

/** https://adventofcode.com/2026/day/4 */
public class Day04 implements Day {

    @Override
    public Object part1(String input) {
        var lines = Input.lines(input);
        long count = 0;

        for (String line : lines) {
            for (int i = 0; i <= line.length(); i++) {
                if (isValid(line, i)) {
                    count += i;
                    break;
                }
            }
        }
        return count;
    }

    @Override
    public Object part2(String input) {
        var lines = Input.lines(input);
        String barcode = String.join("", lines);

        for (int k = 1; k <= barcode.length(); k++) {
            if (isValid(barcode, k)) {
                return k;
            }
        }
        return null;
    }

    private boolean isValid(String barcode, int k) {
        if (k <= 0) {
            return false;
        }

        Map<Integer, Character> m = new HashMap<>();

        for (int i = 0; i < barcode.length(); i++) {
            char c = barcode.charAt(i);
            if (c == '?') {
                continue;
            }

            int idx = i % k;

            if (m.containsKey(idx) && m.get(idx) != c) {
                return false;
            }

            m.put(idx, c);
        }

        return true;
    }
}