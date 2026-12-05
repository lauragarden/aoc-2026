package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.util.*;
import java.util.stream.*;

/** https://adventofcode.com/2026/day/5 */
public class Day05 implements Day {

    @Override
    public Object part1(String input) {
        String[] parts = input.strip().split(" ");
        List<String> buttons = new ArrayList<>();
        for (String part : parts) {
            buttons.add(part.substring(1, part.length() - 1));
        }

        Set<Long> reached = new HashSet<>();
        reached.add(0L);

        for (int round = 0; round < 3; round++) {
            Set<Long> next = new HashSet<>(reached);
            for (long value : reached) {
                for (String button : buttons) {
                    next.add(press(value, button));
                }
            }
            reached = next;
        }

        long sum = 0;
        for (long value : reached) {
            sum += value;
        }

        return sum;
    }

    @Override
    public Object part2(String input) {
        String[] parts = input.strip().split(" ");
        List<String> buttons = new ArrayList<>();
        for (String part : parts) {
            buttons.add(part.substring(1, part.length() - 1));
        }

        Set<Long> reached = new HashSet<>();
        reached.add(0L);

        while (true) {
            Set<Long> next = new HashSet<>(reached);
            for (long value : reached) {
                for (String button : buttons) {
                    long result = press(value, button);
                    if (result > 9999) {
                        result = value;
                    }
                    next.add(result);
                }
            }
            if (next.size() == reached.size()) {
                break;
            }
            reached = next;
        }

        long sum = 0;
        for (long value : reached) {
            sum += value;
        }
        return sum;
    }

    private long press(long value, String button) {
        if (button.equals("oct")) {
            return Long.parseLong(Long.toOctalString(value));
        } else if (button.equals("bksp")) {
            String s = String.valueOf(value);
            if (s.length() == 1) {
                return 0;
            }
            return Long.parseLong(s.substring(0, s.length() - 1));
        } else if (button.startsWith("*")) {
            long a = Long.parseLong(button.substring(1));
            return value * a;
        } else if (button.startsWith("/")) {
            long a = Long.parseLong(button.substring(1));
            return value / a;
        } else if (button.contains("->")) {
            String[] ab = button.split("->");
            String s = String.valueOf(value);
            return Long.parseLong(s.replace(ab[0], ab[1]));
        } else {
            if (value == 0) {
                return Long.parseLong(button);
            }
            return Long.parseLong(value + button);
        }
    }

}
