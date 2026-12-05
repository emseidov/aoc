(ns aoc.day02-test
  (:require [aoc.day02 :as day02]
            [aoc.test-utils :refer [read-examples]]
            [clojure.test :refer [are deftest is]]))

(def examples (read-examples 2))

(deftest parse-program-test
  (is (= ["o" "b" "b" "v" "b"] (day02/parse-program (examples 0)))))

(deftest build-waypoints-test
  (is (= "roygbvroygbv" (day02/build-waypoints ["o"]))))

(deftest rearrange-program-test
  (is (= ["r" "r" "b" "b" "y" "y"]
         (day02/rearrange-program (day02/parse-program (examples 4))))))

(deftest part1-test
  (are [input travel-distance] (= travel-distance (day02/part1 input))
    (examples 0) 16
    (examples 1) 11
    (examples 2) 30
    (examples 3) 35))

(deftest part2-test
  (are [input travel-distance] (= travel-distance (day02/part2 input))
    (examples 4) 32
    (examples 5) 33
    (examples 6) 55
    (examples 7) 103))
