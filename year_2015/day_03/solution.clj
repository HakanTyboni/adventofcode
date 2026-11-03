(ns year-2015.day-03.solution)

(def input (slurp "year_2015/day_03/input.txt"))



(defn distinc-house [directions]
  (reduce
   (fn [[north-south east-west visited] dir]
     (let [[north-south east-west]
           (cond
             (= dir \^) [(inc north-south) east-west]
             (= dir \v) [(dec north-south) east-west]
             (= dir \>) [north-south (inc east-west)]
             (= dir \<) [north-south (dec east-west)])]
       [north-south east-west (conj visited (format "p%s_%s" north-south east-west))]))
   [0 0 #{}]
   (seq directions)))


(comment

  (count (nth (distinc-house "^>v<") 2)))
