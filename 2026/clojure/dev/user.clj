(ns user
  (:require [clojure.pprint :refer [pprint]]))

(defn spy
  "Returns `x` after pretty-printing it with an optional `label`."
  ([x]
   (pprint x)
   x)
  ([label x]
   (print label "")
   (pprint x)
   x))
