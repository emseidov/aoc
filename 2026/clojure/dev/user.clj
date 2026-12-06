(ns user
  (:require [clojure.pprint :refer [pprint]]))

(defn spy
  "Pretty-prints `x` and returns it, for peeking inside pipelines."
  [x]
  (pprint x)
  x)
