# Day 3: Foggy Forest

* [Problem statement](https://adventofcode.com/2026/day/3)
* [Solution code](../src/aoc/day03.clj)

## Thoughts

I spiralled hard on day 3, which was both good and bad in a way. Good,
because I spent time on things I was always curious about, and bad, because
that time could've gone into keeping up with the event (I'm writing this on
day 9, lol). But overall, I think even the bad spiralling was worth it, since my
aim here is to learn anyway. I just hope I'm able to finish the event _this_ year.

The puzzle's ask is simple: you're given a map of trees (`#`) and empty
ground (`.`), and your task is to find the number of squares whose corners
are trees. Part two is the same, but you also have to count the rotated
squares:

```
# . # . . . .
. . . . . . .
# . # . . . .
. . . . # . .
. . . . . . #
. . . # . . .  part 1: 1 square
. . . . . # .  part 2: 2 squares
```

I went with a simple approach, which ended up working nicely for both parts:
go over every tree in the map, use it as the top-left corner, project squares
of every size that fit within the map from there, and count the ones whose
corners are all trees. For part two, I used the same idea but added
_tilting_, which worked out for counting the rotated squares too. Here's the
approach visualized:

<p align="center">
  <img src="day03.gif" alt="Part 1 and part 2 searching for squares">
</p>

I liked this puzzle because solving part two made me use pen and paper. I
had to write down the positions of the corners before and after rotation and
try to see the pattern of how they change when tilting.

## Learnings

### The big ones

* I did the [day 1](day01.md) thing again, just on a different level 😄 On
  day 1, I started out by writing generic utils like `sort-by-frequency` and
  `product-of` that could be used by future puzzles, but then decided not to.
  Here, I spent hours trying to make `count-squares` work as a general
  `count-shapes` function, so triangles or whatever other shape might come
  next could just be described declaratively and plugged in.

  In both cases, I was basically trying to predict the future, and spent
  time designing things that might never be needed (which in AoC will
  literally never be needed). And the problem with that in general is that
  most of the time
  [you aren't gonna need it](https://martinfowler.com/bliki/Yagni.html)
  (YAGNI), and even if you do, the design you guessed could be wrong anyway,
  so the time and effort you put into it outweighs what you get back,
  compared to just going with the simple solution.

  So going forward, the only design I'll force on my code is probably the
  single responsibility principle and DRY.

* The second big learning, I think, is about writing. I usually learn much
  better when I write things down. If I hadn't written these notes here, I
  would've written a version of them for myself internally. But one problem I
  have is polishing too much. I mean, when you read a beautifully written
  blog post, you kinda want to do the same, but it's not something I can
  sustain. I do want to write, though, since I value the communication
  between people. One of the things that made me like programming so much was
  reading blog posts where people share what they learned. That's actually
  how I found FP and Clojure too, by stumbling on random blogs.

  So going forward, I'll try two things:
  1. Being aware of the
     [maximizing and satisficing](https://en.wikipedia.org/wiki/Satisficing)
     mindsets. Instead of trying to maximize my writing and running into
     endless polishing, I'll just ask myself if it's satisfactory enough. And
     often it is.
  2. [Writing a draft first, and then polishing it](https://www.themarginalian.org/2013/11/22/bird-by-bird-anne-lamott/),
     or "shitty first drafts", as Anne Lamott calls it. Programming has the
     same idea,
     ["make it work, make it right, make it fast"](https://wiki.c2.com/?MakeItWorkMakeItRightMakeItFast)
     by Kent Beck.

### Debugging

* While trying to work out the boundary math in part two, I realized I needed
  something to inspect the pipelines. I ended up simply adding a `spy` fn in
  my [`user.clj`](../dev/user.clj), but before that I tried:
  1. [hashp](https://github.com/weavejester/hashp) (`#p`), but it didn't
     work out of the box. Its output didn't show up in
     [Conjure](https://github.com/Olical/conjure).
  2. `tap>`, and learned that it's not really a print util, but more of a
     "broadcast a value" thing. You can tap to `println`, but it's built for
     tools like [Portal](https://github.com/djblue/portal), so it was more
     than I needed.
  3. [Snitch](https://github.com/AbhinavOmprakash/snitch), which I learned
     about from
     [_Programming Clojure_](https://pragprog.com/titles/shcloj3/programming-clojure-third-edition/),
     is interesting, but it only captures args and `let` bindings, not the
     pipeline steps I needed.
  4. [FlowStorm](https://github.com/flow-storm/flow-storm-debugger) and its
     Emacs integration, [CIDER Storm](https://github.com/flow-storm/cider-storm),
     which I think is exactly the kind of tool you'll need when programming
     day to day. It records every step of a run, pipelines included, and lets
     you basically time travel through them, without having to change your
     code. I also noticed that while Emacs has a frontend for FlowStorm,
     Vim/Neovim doesn't yet, so this might be a very nice OSS project to work
     on.

### Naming

* Core's namespaces are named by subject (`clojure.string`, not
  `clojure.strings`), so I followed that and went with `aoc.util`, and also
  renamed `aoc.test-utils` to `aoc.test-util`.
* Core's docstrings mostly start with "Returns", and the Clojure Style Guide
  adds a full summary on the first line and args in backticks, so I updated
  some of my docstrings to do the same.
* I wasn't sure about the argument order for `count-squares`, but turns out
  core kinda has a rule for it. Seq fns like `map` and `filter` take the seq
  last, while collection fns like `get-in` and `assoc` take the collection
  first. `tree-map` is basically a collection, so I put it first.
* Core's suffixes name the role of an argument, like `sort-by`, `get-in` and
  `merge-with`. So `make-squares-at` says it works from one position.
* At first I named the option for counting rotated squares just `:rotated?`,
  for brevity, but it's ambiguous. It could also mean only rotated squares. So I
  followed Zach Tellman's advice from
  [_Elements of Clojure_](https://elementsofclojure.com/) to keep names
  narrow, and went with `:include-rotated?`, which says exactly what it does.

### Clojure

* I stumbled on
  [`add-lib`](https://clojure.org/news/2024/09/05/clojure-1-12-0#add_libs)
  while trying to install core.matrix. It's been around since Clojure 1.12,
  and it lets you pull in a library right from the REPL and start playing
  with it, without restarting anything. Super cool.
* Keyword args with `& {:keys [...] :or {...}}` work nicely for optional
  settings, and `:or` can even refer to earlier params.
* Turns out they used to be discouraged because they didn't compose well
  with options maps, but
  [since Clojure 1.11](https://clojure.org/news/2021/03/18/apis-serving-people-and-programs)
  a kwargs fn also accepts a trailing map, so both `:include-rotated? true`
  and `{:include-rotated? true}` work now.
* Something I'd wanted to look into for a long time, and finally confirmed:
  `ns` is just a macro, and the `:require` clauses inside it are just data.
  It takes the code as is, so you don't have to quote anything inside it.
* `require`, on the other hand, is a function, and functions evaluate their
  args first. So when you call it directly, you have to quote them, like
  `(require '[clojure.string :as str])`.
* This one tripped me up, and it's kinda strange I never ran into it before.
  `#(foo %2)` works fine and just ignores the first arg, but `#(foo %1)` only
  takes one arg, so it breaks if it gets called with two. In that case you
  need `(fn [pos _] ...)`.
* Use chars instead of strings for single characters, like `\#` instead of
  `"#"`.
* Vector destructuring supports `:as` and `&` too, like
  `[[row col :as pos] & more]`.

### Tooling

* While working on day 3, it came to me that visualizing my solutions might
  be fun. This time I did it with an LLM, but next year I'd like to do it
  myself with [Clerk](https://github.com/nextjournal/clerk) notebooks, maybe
  starting from the
  [advent-of-clerk](https://github.com/nextjournal/advent-of-clerk) template.
* Renaming my `:nrepl` alias to `:dev` made my clojure-lsp config
  unnecessary, since clojure-lsp picks up the `:dev` and `:test` aliases by
  default.
* I looked for something like npm to manage dependencies from the CLI, and
  found [neil](https://github.com/babashka/neil). It can add and upgrade
  deps, but it can't remove them, so I'm not sure I'll keep using it.
* I somehow forgot this one, but it's really nice for fixups. You make a
  fixup commit with `git commit --fixup <sha>`, and then
  `git rebase -i --autosquash <sha>~` squashes it right into the original,
  where `~` means the commit's parent.
