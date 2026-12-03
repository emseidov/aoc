(ns aoc.day02
  "Day 2: Fulminating Farmland."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def color-pattern "roygbv")

(defn parse-program
  "Parses `input` into a sequence of color instructions."
  [input]
  (-> input
      str/trim
      (str/split #"")))

(defn build-waypoints
  "Returns a waypoint string long enough for the robot to follow `program`."
  [program]
  (->> color-pattern
       (repeat (inc (count program)))
       str/join))

(defn calc-travel-distance
  "Returns the distance the robot travels following `program`."
  [program]
  (let [waypoints (build-waypoints program)]
    (reduce (fn [travel-distance instruction]
              (str/index-of waypoints
                            instruction
                            (inc travel-distance)))
            0
            program)))

(defn rearrange-program
  "Reorders `program` so each instruction moves the robot as far as possible."
  [program]
  (let [color-pattern-rank {"r" 6 "o" 1 "y" 2 "g" 3 "b" 4 "v" 5}]
    (sort-by color-pattern-rank > program)))

(defn part1
  "Returns the distance the robot travels following the program in `input`."
  [input]
  (->> input
       parse-program
       calc-travel-distance))

(defn part2
  "Returns how far the robot travels with the rearranged program in `input`."
  [input]
  (->> input
       parse-program
       rearrange-program
       calc-travel-distance))

(comment
  (def input (slurp (io/resource "day02.txt")))

  (part1 input)
  (part2 input))
