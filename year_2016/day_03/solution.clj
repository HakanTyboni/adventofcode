(ns year-2016.day-03.solution
  (:require [clojure.string :as str]))

(def input
  (->> (slurp "year_2016/day_03/input.txt")
       str/split-lines
       (mapv #(mapv parse-long (re-seq #"\d+" %)))))


(defn ok? [[x y z]]
  (and (> (+ x y) z)
       (> (+ x z) y)
       (> (+ y z) x)))

(defn transpose-vector [v]
  (reduce (fn [columns row]
            (-> columns
                (update 0 conj (nth row 0))
                (update 1 conj (nth row 1))
                (update 2 conj (nth row 2))))
          [[] [] []] v))

(defn group-of-tree[v]  
  (mapcat transpose-vector (partition 3 v))
  )



(comment
  
  ;part 1 -> 862
  (reduce (fn [a b]            
            (if (ok? b)
              (inc a)              
              a
              )            
            ) 0 input)


  ;part 2 -> 1577
  (reduce (fn [a b]
            (if (ok? b)
              (inc a)              
              a)
            ) 0 (group-of-tree input))


  ;
  )
