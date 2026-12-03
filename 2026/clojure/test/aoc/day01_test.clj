(ns aoc.day01-test
  (:require [clojure.test :refer [deftest is]]
            [aoc.day01 :as day01]))

(def test-input
  "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(deftest parse-ids-test
  (is (= [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76]
         (day01/parse-ids test-input))))

(deftest sort-ids-by-frequency-test
  (is (= [57 43 76 78 45 55]
         (day01/sort-ids-by-frequency (day01/parse-ids test-input)))))

(deftest part1-test
  (is (= 186276 (day01/part1 test-input))))

(deftest part2-test
  (is (= 193050 (day01/part2 test-input))))
