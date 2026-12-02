(ns year-2016.day-01.solution
  (:require [clojure.string :as str]))

(def input (str/split (slurp "year_2016/day_01/input.txt") #", "))

(def compass ["N" "W" "S" "E"])



; part 2 save all "road"
(defn line-points [[from-x from-y] [to-x to-y]]
  (let [step-x (compare to-x from-x)       
        step-y (compare to-y from-y)
        length (max (abs (- to-x from-x))
                    (abs (- to-y from-y)))]
    (for [i (range 1 (inc length))]        
      [(+ from-x (* i step-x))
       (+ from-y (* i step-y))])))


(defn move [position [turn step]]
  (let [new-dir (mod (+ (:dir position) (if (= turn \L) 1 -1)) 4)
        direction (nth compass new-dir)
        start-x (:x position)
        start-y (:y position)
        position (assoc position :dir new-dir)
        position (case direction
                   "N" (update position :y - step)
                   "S" (update position :y + step)
                   "W" (update position :x - step)
                   "E" (update position :x + step))]
    (update position :visited into (line-points [start-x start-y][(:x position) (:y position)]))))


(defn walk [input]
  (reduce (fn [a turn]
            (move a [(first turn) (Integer/parseInt (subs turn 1))]))
          {:x 0 :y 0 :dir 0 :visited [[0 0]]}
          input))


(comment

  ;part 1 -> 250
  (let [result (walk input)]
    (+ (abs (:x result))
       (abs (:y result))))


  ;part 2 -> 151 (find first crossing road distance from 0 0)
  (reduce +
          (map abs
               (reduce (fn [acc pos]
                         (if (contains? (:seen acc) pos)
                           (reduced pos)
                           (update acc :seen conj pos)))
                       {:seen #{}}
                       (:visited (walk input)))))



 

  )