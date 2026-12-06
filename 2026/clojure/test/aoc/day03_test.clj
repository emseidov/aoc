(ns aoc.day03-test
  (:require [aoc.day03 :as day03]
            [aoc.test-utils :refer [read-examples]]
            [clojure.test :refer [are deftest is]]))

(def examples (read-examples 3))

(deftest parse-map-test
  (is (= [[\# \. \. \. \#]
          [\. \. \. \. \.]
          [\. \. \. \. \.]
          [\. \. \. \. \.]
          [\# \. \. \. \#]]
         (day03/parse-map (examples 0)))))

(deftest make-square-corners-test
  (is (= [[1 2] [1 4] [3 4] [3 2]]
         (day03/make-square-corners [1 2] 2))))

(deftest square?-test
  (let [tree-map (day03/parse-map (examples 0))]
    (are [corners expected] (= expected (day03/square? tree-map corners))
      [[0 0] [4 0] [0 4] [4 4]] true
      [[0 0] [1 0] [0 1] [1 1]] false)))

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
