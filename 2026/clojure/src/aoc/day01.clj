(ns aoc.day01
  "Day 1: Dusty Shed."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn parse-ids
  "Parses `input` into a sequence of numeric IDs."
  [input]
  (->> input
       str/split-lines
       (map parse-long)))

(defn sort-ids-by-frequency
  "Returns the unique IDs in `ids`, from most to least frequent."
  [ids]
  (->> ids
       frequencies
       (sort-by val >)
       (map key)))

(defn part1
  "Returns the product of the three most common IDs in `input`."
  [input]
  (->> input
       parse-ids
       sort-ids-by-frequency
       (take 3)
       (reduce *)))

(defn part2
  "Returns the product of the three least common IDs in `input`."
  [input]
  (->> input
       parse-ids
       sort-ids-by-frequency
       (take-last 3)
       (reduce *)))

(comment
  (require '[aoc.test-utils :refer [read-examples]])

  (def example (first (read-examples 1)))

  (part1 example) ; => 186276
  (part2 example) ; => 193050

  (def input (slurp (io/resource "day01.txt")))

  (part1 input)
  (part2 input))
