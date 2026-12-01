package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.util.*;
import java.util.stream.*;

/** https://adventofcode.com/2026/day/1 */
public class Day01 implements Day {

    @Override
    public Object part1(String input) {
        var lines = Input.lines(input).toArray();
        HashMap<String, Integer> count = new HashMap<String, Integer>();
        for(int i = 0; i < lines.length; i++) {
            if(count.get(lines[i]) == null) {
                count.put((String) lines[i], 1);
            }
            else {
                Integer currentCount = count.get(lines[i]);
                count.put((String) lines[i], ++currentCount);
            }
        }
        Map<String, Integer> sorted = count.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
        List<Long> topThree = sorted.keySet().stream()
                .limit(3)
                .map(s -> Long.parseLong(s.trim()))
                .toList();
        System.out.print(topThree);

        long product = 1;
        for (long n : topThree) {
            product *= n;
        }
        return product;
    }

    @Override
    public Object part2(String input) {
        var lines = Input.lines(input).toArray();
        HashMap<String, Integer> count = new HashMap<String, Integer>();
        for(int i = 0; i < lines.length; i++) {
            if(count.get(lines[i]) == null) {
                count.put((String) lines[i], 1);
            }
            else {
                Integer currentCount = count.get(lines[i]);
                count.put((String) lines[i], ++currentCount);
            }
        }
        Map<String, Integer> sorted = count.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
        List<Long> topThree = sorted.keySet().stream()
                .limit(3)
                .map(s -> Long.parseLong(s.trim()))
                .toList();
        System.out.print(topThree);

        long product = 1;
        for (long n : topThree) {
            product *= n;
        }
        return product;
    }
}
