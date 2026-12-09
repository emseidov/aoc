(ns aoc.day03-test
  (:require [aoc.day03 :as day03]
            [aoc.test-util :refer [read-examples]]
            [clojure.test :refer [are deftest is]]))

(def examples (read-examples 3))

(deftest parse-map-test
  (is (= [[\# \. \. \. \#]
          [\. \. \. \. \.]
          [\. \. \. \. \.]
          [\. \. \. \. \.]
          [\# \. \. \. \#]]
         (day03/parse-map (examples 0)))))

(deftest tree?-test
  (let [tree-map (day03/parse-map (examples 0))]
    (are [pos tree?] (= tree? (day03/tree? tree-map pos))
      [0 0] true
      [0 1] false)))

(deftest make-squares-at-test
  (are [pos map-size include-rotated? square-count]
       (= square-count
          (count (day03/make-squares-at pos
                                        map-size
                                        :include-rotated? include-rotated?)))
    [1 2] 5 false 2
    [1 2] 5 true 5
    [0 4] 5 true 0))

(deftest square?-test
  (let [tree-map (day03/parse-map (examples 0))]
    (are [corners square?] (= square? (day03/square? tree-map corners))
      [[0 0] [0 4] [4 4] [4 0]] true
      [[0 0] [0 1] [1 1] [1 0]] false)))

(deftest count-squares-test
  (are [example include-rotated? square-count]
       (= square-count
          (day03/count-squares (day03/parse-map example)
                               :include-rotated? include-rotated?))
    (examples 0) false 1
    (examples 14) true 6))

(deftest part1-test
  (are [example square-count] (= square-count (day03/part1 example))
    (examples 0) 1
    (examples 1) 1
    (examples 2) 1
    (examples 3) 1
    (examples 4) 2
    (examples 5) 2
    (examples 6) 2
    (examples 7) 2
    (examples 8) 5
    (examples 9) 30))

(deftest part2-test
  (are [example square-count] (= square-count (day03/part2 example))
    (examples 10) 1
    (examples 11) 1
    (examples 12) 1
    (examples 13) 1
    (examples 14) 6
    (examples 15) 6
    (examples 16) 5
    (examples 17) 196))
