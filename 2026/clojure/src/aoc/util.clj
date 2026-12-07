(ns aoc.util)

(defn index-seq
  "Returns a lazy seq of all `[row col]` indices in the 2D `matrix`."
  [matrix]
  (for [row (range (count matrix))
        col (range (count (matrix row)))]
    [row col]))
