# Day 01: Dusty Shed

* [Problem statement](https://adventofcode.com/2026/day/1)
* [Solution code](../src/aoc/day01.clj)

## Thoughts

Damn, I'm tired 😄 Setting up the project, deciding on all the little things and writing
almost everything by hand took a while (I only use clankers for non-code text and as a rubber duck here),
so this note will be short: this was a sweet little puzzle to start AoC with, and I hope this time I
make it to the end and all the effort of setting up is worth it.

## Learnings

* I started out by writing super generic utils like `sort-by-frequency` and `product-of` that
  part 1, part 2 and future solutions could use, but then realized that's not how you're
  supposed to be writing Clojure 😄 (Linus Torvalds'
  [rant on pointless helpers](https://lore.kernel.org/lkml/CAHk-=wjLCqUUWd8DzG+xsOn-yVL0Q=O35U9D6j6=2DUWX52ghQ@mail.gmail.com/)
  started playing in my head, lol.)
* What worked better was abstracting around the puzzle's own concepts, like `parse-ids` and
  `sort-ids-by-frequency`, which made the parts read almost like the puzzle itself.
* The JS part of my brain got bumped again by how
  [`sort`](https://clojuredocs.org/clojure.core/sort) and
  [`sort-by`](https://clojuredocs.org/clojure.core/sort-by) work in Clojure compared to
  [JS's `sort`](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Global_Objects/Array/sort).
  In Clojure you can just pass `>` or `<` as the comparator, while JS always wants a number back.
* Sorting a map gives you a seq of map entries (`MapEntry`) back, not a map. They print and
  act like vectors, so you can use them both with vector destructuring and with `key` and
  `val`. Like:

  ```clojure
  (def entries (sort-by val {:a 2 :b 1})) ; => ([:b 1] [:a 2])

  (map key entries) ; => (:b :a)
  (map val entries) ; => (1 2)

  (map (fn [[k _]] k) entries) ; => (:b :a)
  (map (fn [[_ v]] v) entries) ; => (1 2)

  (val [:b 1]) ; => ClassCastException, a plain vector isn't a map entry
  ```
* Docstrings have more rules than I thought: the first line should be a full sentence, args go
  in backticks, extra lines are indented two spaces (lined up with the opening quote, not the
  text, because `clojure.repl/doc` expects exactly two spaces), and the `ns` can have one
  too. It's all in the [Clojure Style Guide](https://guide.clojure.style/#documentation).
* Also got some practice with project setup this year: moved from Leiningen to `deps.edn`,
  used Babashka tasks for `bb run`, `bb test` and `bb repl`, and mise for the tool versions.
* Used `.gitkeep` for the first time, yay! Git doesn't track empty folders, and since the inputs
  in `resources/` are gitignored (AoC asks not to commit them), the folder would be missing in a
  fresh clone without it.
* For the product I used `(apply *)` at first, but I think semantically `(reduce *)` is better,
  since you're just multiplying the numbers one by one.
