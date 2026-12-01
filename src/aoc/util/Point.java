package aoc.util;

import java.util.List;

/** 2D point. x = column, y = row (y grows downward, like in the input text). */
public record Point(int x, int y) {
    public Point plus(Point o) {
        return new Point(x + o.x, y + o.y);
    }

    public Point minus(Point o) {
        return new Point(x - o.x, y - o.y);
    }

    public Point times(int k) {
        return new Point(x * k, y * k);
    }

    public Point move(Direction d) {
        return plus(d.delta());
    }

    public int manhattan(Point o) {
        return Math.abs(x - o.x) + Math.abs(y - o.y);
    }

    /** Up, right, down, left. */
    public List<Point> neighbors4() {
        return Direction.ALL.stream().map(this::move).toList();
    }

    /** All 8 surrounding points, including diagonals. */
    public List<Point> neighbors8() {
        var result = new java.util.ArrayList<Point>(8);
        for (int dy = -1; dy <= 1; dy++)
            for (int dx = -1; dx <= 1; dx++)
                if (dx != 0 || dy != 0) result.add(new Point(x + dx, y + dy));
        return result;
    }
}
