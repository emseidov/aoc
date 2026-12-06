(ns aoc.day03
  "Day 3: Foggy Forest."
  (:require [clojure.core.matrix :as m]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(defn parse-map
  "Parses `input` into a tree map, as a vector of character rows."
  [input]
  (->> input
       str/split-lines
       (mapv vec)))

(defn tree?
  "Returns true if there is a tree at `pos` in `tree-map`."
  [tree-map pos]
  (= \# (get-in tree-map pos)))

(defn make-square-corners
  "Returns the corners of the square at `pos` with side length `size`.
  Corners go clockwise from the top-left."
  [[row col] size]
  [[row col]
   [row (+ col size)]
   [(+ row size) (+ col size)]
   [(+ row size) col]])

(defn square?
  "Returns true if all `corners` are trees in `tree-map`."
  [tree-map corners]
  (every? #(tree? tree-map %) corners))

(defn count-squares-at
  "Returns the number of squares in `tree-map` that start at `pos`."
  [tree-map [row col :as pos]]
  (let [map-size (count tree-map)
        square-sizes (range 1 (min (- map-size row)
                                   (- map-size col)))]
    (->> square-sizes
         (map #(make-square-corners pos %))
         (filter #(square? tree-map %))
         count)))

(defn count-squares
  "Returns the number of squares in `tree-map`."
  [tree-map]
  (->> (m/index-seq tree-map)
       (filter #(tree? tree-map %))
       (map #(count-squares-at tree-map %))
       (reduce +)))

(defn part1
  "Returns the number of squares in the tree map from `input`."
  [input]
  (-> input
      parse-map
      count-squares))

(comment
  (require '[aoc.test-utils :refer [read-examples]])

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

  (def input (slurp (io/resource "day03.txt")))

  (part1 input))
