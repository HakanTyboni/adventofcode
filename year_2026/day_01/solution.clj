(ns year-2026.day-01.solution
  (:require [clojure.string :as str]
            [clojure.edn :as edn]))

(def input (str/split-lines (slurp "year_2026/day_01/input.txt")))


(comment

  ;part 1 52416072
  (->> input
       (frequencies)
       (sort-by second >)
       (take 3)
       (map first)
       (map edn/read-string)
       (apply *))

  

  (->> input
       (frequencies)
       (sort-by second)
       (take 3)
       (map first)
       (map edn/read-string)
       (reduce *))

  )


