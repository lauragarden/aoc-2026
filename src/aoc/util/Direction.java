package aoc.util;

import java.util.List;

public enum Direction {
    UP(0, -1), RIGHT(1, 0), DOWN(0, 1), LEFT(-1, 0);

    public static final List<Direction> ALL = List.of(values());

    private final Point delta;

    Direction(int dx, int dy) {
        this.delta = new Point(dx, dy);
    }

    public Point delta() {
        return delta;
    }

    public Direction turnRight() {
        return values()[(ordinal() + 1) % 4];
    }

    public Direction turnLeft() {
        return values()[(ordinal() + 3) % 4];
    }

    public Direction opposite() {
        return values()[(ordinal() + 2) % 4];
    }

    /** Parses ^ > v < as well as U R D L / N E S W. */
    public static Direction of(char c) {
        return switch (c) {
            case '^', 'U', 'N' -> UP;
            case '>', 'R', 'E' -> RIGHT;
            case 'v', 'D', 'S' -> DOWN;
            case '<', 'L', 'W' -> LEFT;
            default -> throw new IllegalArgumentException("Not a direction: " + c);
        };
    }
}
