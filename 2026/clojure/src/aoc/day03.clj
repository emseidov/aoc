(ns aoc.day03
  "Day 3: Foggy Forest."
  (:require [aoc.util :as util]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(defn parse-map
  "Parses `input` into a tree map, as a grid of chars."
  [input]
  (->> input
       str/split-lines
       (mapv vec)))

(defn tree?
  "Returns true if there is a tree at `pos` in `tree-map`."
  [tree-map pos]
  (= \# (get-in tree-map pos)))

(defn make-squares-at
  "Returns the squares at `[row col]` that fit in a map of `map-size`.
  Includes rotated squares when `:include-rotated?` is true.
  Corners go clockwise from `[row col]`."
  [[row col] map-size & {:keys [include-rotated?]}]
  (for [size (range 1 (min (- map-size row)
                           (- map-size col)))
        :let [max-tilt (if include-rotated?
                         (min col (- map-size row size 1))
                         0)]
        tilt (range (inc max-tilt))]
    [[row col]
     [(+ row tilt) (+ col size)]
     [(+ row tilt size) (- (+ col size) tilt)]
     [(+ row size) (- col tilt)]]))

(defn square?
  "Returns true if all `corners` are trees in `tree-map`."
  [tree-map corners]
  (every? #(tree? tree-map %) corners))

(defn count-squares
  "Returns the number of squares in `tree-map`.
  Includes rotated squares when `:include-rotated?` is true."
  [tree-map & {:keys [include-rotated?]}]
  (->> (util/index-seq tree-map)
       (filter #(tree? tree-map %))
       (mapcat #(make-squares-at %
                                 (count tree-map)
                                 :include-rotated? include-rotated?))
       (filter #(square? tree-map %))
       count))

(defn part1
  "Returns the number of grid-aligned squares in the tree map from `input`."
  [input]
  (-> input
      parse-map
      count-squares))

(defn part2
  "Returns the number of squares at any rotation in the tree map from `input`."
  [input]
  (-> input
      parse-map
      (count-squares :include-rotated? true)))

(comment
  (require '[aoc.test-util :refer [read-examples]])

  (def examples (read-examples 3))

  (part1 (examples 0)) ; => 1
  (part1 (examples 1)) ; => 1
  (part1 (examples 2)) ; => 1
  (part1 (examples 3)) ; => 1
  (part1 (examples 4)) ; => 2
  (part1 (examples 5)) ; => 2
  (part1 (examples 6)) ; => 2
  (part1 (examples 7)) ; => 2
  (part1 (examples 8)) ; => 5
  (part1 (examples 9)) ; => 30

  (part2 (examples 10)) ; => 1
  (part2 (examples 11)) ; => 1
  (part2 (examples 12)) ; => 1
  (part2 (examples 13)) ; => 1
  (part2 (examples 14)) ; => 6
  (part2 (examples 15)) ; => 6
  (part2 (examples 16)) ; => 5
  (part2 (examples 17)) ; => 196

  (def input (slurp (io/resource "day03.txt")))

  (part1 input)
  (part2 input))
