package aoc.days;

import aoc.Day;
import aoc.util.*;

import java.sql.Array;
import java.util.*;
import java.util.stream.*;


/** https://adventofcode.com/2026/day/3 */
public class Day03 implements Day {

    public class Point {
        public int x;
        public int y;

        public Point(int row, int col) {
            x = row;
            y = col;
        }
    }

    @Override
    public Object part1(String input) {
        var lines = Input.lines(input);
        char[][] grid = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }

        List<Point> points = new ArrayList<Point>();

        long total = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == '#') {
                    points.add(new Point(row, col));
                    for (int size = 1; row + size < grid.length && col + size < grid[row].length; size++) {
                        if (grid[row][col + size] == '#'
                                && grid[row + size][col] == '#'
                                && grid[row + size][col + size] == '#') {
                            total++;
                        }
                    }
                }
            }
        }
        return total;
    }

    @Override
    public Object part2(String input) {
        var lines = Input.lines(input);
        char[][] grid = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }

        long total = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == '#') {
                    for (int dr = 0; dr < grid.length; dr++) {
                        for (int dc = 1; dc < grid.length; dc++) {
                            int r2 = row + dr;
                            int c2 = col + dc;
                            int r3 = row + dr + dc;
                            int c3 = col + dc - dr;
                            int r4 = row + dc;
                            int c4 = col - dr;

                            if (isTree(grid, r2, c2)
                                    && isTree(grid, r3, c3)
                                    && isTree(grid, r4, c4)) {
                                total++;
                            }
                        }
                    }
                }
            }
        }
        return total;
    }

    private boolean isTree(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return false;
        }
        return grid[r][c] == '#';
    }
}


