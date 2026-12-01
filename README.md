# Advent of Code 2026 — Java

Plain Java (JDK 21+), no build tool. Run everything through `./aoc`.

## One-time setup

To download inputs automatically, copy your session cookie (browser dev tools →
Application/Storage → Cookies → `session` on adventofcode.com) into `.session`:

```sh
echo "53616c7465645f5f..." > .session
```

It's gitignored. Without it, `./aoc new` creates an empty input file for you to paste into.

## Daily workflow

```sh
./aoc new          # creates src/aoc/days/DayXX.java for today + downloads input and example
./aoc open         # opens the puzzle in the browser
./aoc run -e       # run the latest day against the example
./aoc run          # run the latest day against the real input
./aoc run 3        # run a specific day
```

The example is guessed from the puzzle page (first code block after the word
"example"), so check that it's the right one. If a puzzle has a different
example for part 2, paste it into `inputs/dayXX.example.txt` yourself, or run
`./aoc example` to re-download the first one.

## Layout

```
src/aoc/Main.java         runner (loads input, times both parts)
src/aoc/Day.java          interface: Object part1(String), Object part2(String)
src/aoc/days/DayXX.java   your solutions
src/aoc/util/             Input (lines, blocks, ints, longs), Grid, Point, Direction
template/Day.java.tmpl    what `./aoc new` copies; edit it to taste
tools/FetchExample.java   pulls the example input from the puzzle page
inputs/                   puzzle inputs (gitignored, AoC asks you not to publish them)
```

`part1`/`part2` can return anything (int, long, String...). Return `null` and
the runner prints "(not implemented)".
