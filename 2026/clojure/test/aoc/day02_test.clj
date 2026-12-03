(ns aoc.day02-test
  (:require [clojure.test :refer [are deftest is]]
            [aoc.day02 :as day02]))

(def test-input1 "obbvb")
(def test-input2 "roygbv")
(def test-input3 "vbgyor")
(def test-input4 "vvvvvv")
(def test-input5 "rybryb")
(def test-input6 "vrvbvg")
(def test-input7 "groovyyoyo")
(def test-input8 "roygbvroygbvroygbv")

(deftest parse-program-test
  (is (= ["o" "b" "b" "v" "b"] (day02/parse-program test-input1))))

(deftest build-waypoints-test
  (is (= "roygbvroygbv" (day02/build-waypoints ["o"]))))

(deftest rearrange-program-test
  (is (= ["r" "r" "b" "b" "y" "y"]
         (day02/rearrange-program (day02/parse-program test-input5)))))

(deftest part1-test
  (are [input travel-distance] (= travel-distance (day02/part1 input))
    test-input1 16
    test-input2 11
    test-input3 30
    test-input4 35))

(deftest part2-test
  (are [input travel-distance] (= travel-distance (day02/part2 input))
    test-input5 32
    test-input6 33
    test-input7 55
    test-input8 103))
