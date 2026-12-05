(ns aoc.test-utils
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn read-examples
  "Returns the example inputs for `day` from its example file.

  Examples are separated by `---` or `--- Part 2` lines."
  [day]
  (-> (format "day%02d-example.txt" day)
      io/resource
      slurp
      (str/split #"\n---.*\n")))
