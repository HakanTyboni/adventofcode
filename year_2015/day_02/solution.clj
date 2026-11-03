(ns year-2015.day-02.solution
  (:require [clojure.string :as str]))

(def input (slurp "year_2015/day_02/input.txt"))



(defn parse-content [content]
  (mapv (fn [line]
          (mapv parse-long (str/split (str/trim line) #"x")))
        (str/split-lines content)))



(defn package-feet [[l w h]]
  (+ (* 2 l w) (* 2 w h) (* 2 h l) (min (* l w) (* w h) (* l h))))







(comment


  (reduce + (map package-feet (parse-content "1x1x10
                                              2x3x4")))



  (reduce + (map package-feet (parse-content input)))
  ;(package-feet (reduce + (parse-content input)))
  )
