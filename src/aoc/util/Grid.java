package aoc.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Mutable character grid, indexed by Point (x = column, y = row). */
public class Grid {
    private final char[][] cells;
    public final int width;
    public final int height;

    public Grid(String input) {
        this.cells = input.lines().map(String::toCharArray).toArray(char[][]::new);
        this.height = cells.length;
        this.width = height == 0 ? 0 : cells[0].length;
    }

    public Grid(int width, int height, char fill) {
        this.width = width;
        this.height = height;
        this.cells = new char[height][width];
        for (char[] row : cells) java.util.Arrays.fill(row, fill);
    }

    public boolean inBounds(Point p) {
        return p.y() >= 0 && p.y() < height && p.x() >= 0 && p.x() < width;
    }

    public char get(Point p) {
        return cells[p.y()][p.x()];
    }

    /** Returns {@code fallback} for points outside the grid instead of throwing. */
    public char getOr(Point p, char fallback) {
        return inBounds(p) ? get(p) : fallback;
    }

    public void set(Point p, char c) {
        cells[p.y()][p.x()] = c;
    }

    /** Every point in the grid, row by row. */
    public List<Point> points() {
        var result = new ArrayList<Point>(width * height);
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++) result.add(new Point(x, y));
        return result;
    }

    /** First point containing {@code c}. */
    public Optional<Point> find(char c) {
        return points().stream().filter(p -> get(p) == c).findFirst();
    }

    /** All points containing {@code c}. */
    public List<Point> findAll(char c) {
        return points().stream().filter(p -> get(p) == c).toList();
    }

    public Grid copy() {
        return new Grid(toString());
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        for (char[] row : cells) sb.append(row).append('\n');
        return sb.toString();
    }
}
