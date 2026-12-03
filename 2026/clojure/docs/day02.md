# Day 02: Fulminating Farmland

* [Problem statement](https://adventofcode.com/2026/day/2)
* [Solution code](../src/aoc/day02.clj)

## Thoughts

This puzzle had me sitting there for a while today with no idea where to start at first, and a
little voice in my head whispering "what if AI made me forget how to solve things on my own?" 😄
Then, thankfully, it slowly came together. I modeled the problem and solved it step by step like
in the good old days. I'd missed that feeling of going from nothing to a working solution.
Wrestling the details with the help of the REPL was a very good experience too, because of the
short feedback loops.

Then came part 2, which has, I think, a small logic hole that threw me off a bit:

> some of the keys on their keyboard are broken, so they can't type the letters they need. The
> only thing they can do is rearrange the colors in the existing program.

Only some keys are broken, yet they can't type anything new, which is kind of a contradiction,
and it made it harder to pin down what it was really asking for. But still, overall I enjoy
the story and feel like it's growing on me.

Looking back at the code, I'm aware `build-waypoints` could be optimized, since it builds a
somewhat bigger string than needed (at most ~6× in the worst case). But the current version is
easy for me to reason about, and the extra size isn't a real problem here, so I left it as it
is for now.

## Learnings

* The decision from yesterday to abstract only around puzzle concepts held up today too.
  Abstracting only for things like `calc-travel-distance` and `rearrange-program`, and then composing
  core Clojure functions, resulted in a program that's easy to follow and read again.
* Had to rethink yesterday's decision to name functions with nouns. Even though the core lib
  has plenty of those, I think starting with a verb is better for two reasons:
  1. You can tell from the name alone that it's a function, not a map or some other value.
  2. The name never collides with what it produces. I first named `calc-travel-distance`
     simply `travel-distance`, but that clashed with the `travel-distance` accumulator inside it.
* Settled on how to name the number part of var names, like `part1`, `part2`. Used clankers to
  scan the clojure.core source for naming patterns, and found that core puts plain numbers
  directly after the word, without a hyphen (`reduce1`, `log10`, `atan2`). The only exceptions are
  `to-array-2d`, where "2d" is a word of its own, and `macroexpand-1`, which comes from Common
  Lisp. Nice little thing, I guess.
* Used `are` in tests for the first time, I think 😄 I roughly get how the rows map onto the
  template, but to understand precisely how it expands into an `is` per row, I'll have to read
  the source later, maybe.
* `slurp` keeps the input file's trailing newline (`\n`), which broke `part1` when I was
  working on it. So you need to trim it first to split cleanly.
