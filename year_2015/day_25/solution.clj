(ns year-2015.day-25.solution
  (:require [clojure.string :as str]
            [clojure.test :refer [is]]))


(def input (str/split-lines (slurp "year_2015/day_25/input.txt")))


(defn increase-horizontal [col]
  (/ (* col (inc col)) 2))

(defn increase-vertical [start-value first-increment steps]
  (+ start-value
     (* steps first-increment)
     (/ (* steps (dec steps)) 2)))

(defn row-&-col->grid-id [row col]
  (increase-vertical
   (increase-horizontal col)
   col
   (dec row)))


(defn get-value [range-nr start-number]
  (reduce (fn [result _]
            (rem (* result 252533) 33554393))
          start-number
          (range (dec range-nr))))


(comment

  ; result -> 2650453
  (time
   (get-value (row-&-col->grid-id 2978 3083) 20151125))

  ;(row-&-col->grid-id 2978 3083)
  ;(get-value (row-&-col->grid-id 1 5))
  
  
  )
