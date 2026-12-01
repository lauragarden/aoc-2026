package aoc;

import java.nio.file.Files;
import java.nio.file.Path;

/** Usage: Main <day> [--example] */
public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("usage: Main <day> [--example]");
            System.exit(1);
        }
        int dayNum = Integer.parseInt(args[0]);
        boolean example = args.length > 1 && (args[1].equals("--example") || args[1].equals("-e"));
        String name = "day%02d".formatted(dayNum);

        Day day;
        try {
            day = (Day) Class.forName("aoc.days.Day%02d".formatted(dayNum)).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            System.err.println("No solution for day " + dayNum + " yet. Run: ./aoc new " + dayNum);
            System.exit(1);
            return;
        }

        Path inputPath = Path.of("inputs", name + (example ? ".example.txt" : ".txt"));
        if (!Files.exists(inputPath)) {
            System.err.println("Missing input file: " + inputPath);
            System.exit(1);
        }
        String input = Files.readString(inputPath).replaceAll("[\\r\\n]+$", "");
        if (input.isBlank()) {
            System.err.println("Input file is empty: " + inputPath);
            System.exit(1);
        }

        System.out.println("=== Day " + dayNum + (example ? " (example)" : "") + " ===");
        run("Part 1", () -> day.part1(input));
        run("Part 2", () -> day.part2(input));
    }

    private static void run(String label, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object result = part.get();
        double ms = (System.nanoTime() - start) / 1e6;
        if (result == null) {
            System.out.println(label + ": (not implemented)");
        } else {
            System.out.printf("%s: %s   [%.2f ms]%n", label, result, ms);
        }
    }
}
