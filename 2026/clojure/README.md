# Advent of Code 2026 - Clojure

Hey there 👋 These are my Clojure solutions for Advent of Code 2026. My aim here is to learn
and fill my knowledge gaps, so I care more about readable code than solving fast. That means
spending time on things like good names, meaningful abstractions, tests, docstrings and
following community conventions. Each day also has a short note with my reflections and what
I learned along the way.

## Solutions

| Day | Name | Source | Notes |
|----:|------|--------|-------|
| 1 | [Dusty Shed](https://adventofcode.com/2026/day/1) | [source](src/aoc/day01.clj) | [notes](docs/day01.md) |
| 2 | [Fulminating Farmland](https://adventofcode.com/2026/day/2) | [source](src/aoc/day02.clj) | [notes](docs/day02.md) |
| 3 | [Foggy Forest](https://adventofcode.com/2026/day/3) | [source](src/aoc/day03.clj) | [notes](docs/day03.md) |

## Requirements

* [Java 21+](https://adoptium.net/)
* [Clojure CLI](https://clojure.org/guides/install_clojure)
* [Babashka](https://babashka.org/) for the task shortcuts

Or just run `mise install` if you have [mise](https://mise.jdx.dev/).

## Usage

Save your puzzle input under the `resources/` folder, like `resources/day01.txt` (those are gitignored, as
[Advent of Code asks](https://adventofcode.com/about) people not to commit inputs).

* `bb run DAY PART`: to get the solution for a specific day and part, e.g. `bb run 1 1`
* `bb test`: to run the tests
* `bb repl`: to start a REPL and then evaluate solutions and run tests from your editor
