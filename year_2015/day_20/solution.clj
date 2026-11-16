(ns year-2015.day-20.solution
  (:require [clojure.string :as str]))

;(def input (str/split-lines (slurp "year_2015/day_20/input.txt")))

(def input 29000000)





(defn give-presents [house-number]
  (reduce
   (fn [total divisor]
     (println )
     (if (zero? (rem house-number divisor))
       (+ total divisor
          (if (= divisor (/ house-number divisor))            
            0            
            (/ house-number divisor)))
       total))
   0
   (range 1 (inc (Math/sqrt house-number)))))


;eatch block under 50 remove 
(defn give-presents-p2 [house-number]
  (reduce
   (fn [total divisor]
     (if (zero? (rem house-number divisor))
       (let [partner (/ house-number divisor)]
         (+ total
            (if (<= partner 50) divisor 0)
            (if (and (not= divisor partner) (<= divisor 50)) partner 0)))
       total))
   0
   (range 1 (inc (long (Math/sqrt house-number))))))




; fix times 11



(comment

  (time (give-presents 51))



  (time (first (filter #(>= (* 11 (give-presents-p2 %)) input) (iterate inc 1))))

  ;
  )
