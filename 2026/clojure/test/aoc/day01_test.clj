(ns aoc.day01-test
  (:require [aoc.day01 :as day01]
            [aoc.test-utils :refer [read-examples]]
            [clojure.test :refer [deftest is]]))

(def example (first (read-examples 1)))

(deftest parse-ids-test
  (is (= [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76]
         (day01/parse-ids example))))

(deftest sort-ids-by-frequency-test
  (is (= [57 43 76 78 45 55]
         (day01/sort-ids-by-frequency (day01/parse-ids example)))))

(deftest part1-test
  (is (= 186276 (day01/part1 example))))

(deftest part2-test
  (is (= 193050 (day01/part2 example))))
