(ns adventofcode.2015.1
  (:require [adventofcode.util :as u])
  (:require '[clojure.string :as str]))

;(def input (u/input))



(defn parse-content [content]
  (mapv (fn [line]
          (mapv parse-long (str/split (str/trim line) #"x")))
        (str/split-lines content)))



(defn package-feet [[l w h]]
  (+ (* 2 l w) (* 2 w h) (* 2 h l) (min (* l w) (* w h) (* l h))))







(comment


  (reduce + (map package-feet (parse-content "1x1x10
                                              2x3x4")))



  (reduce + (map package-feet (parse-content (u/input))))
  ;(package-feet (reduce + (parse-content (u/input))))
  )
