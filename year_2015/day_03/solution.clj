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
       [north-south east-west (conj visited [north-south east-west])]))
   [0 0 #{[0 0]}]
   (seq directions)))


;;;;;;;;part 2

(defn split-path [directions]
  [(take-nth 2 directions)
   (take-nth 2 (rest directions))])

(defn santa-and-robot-path [directions]
  (let [[santa robot] (split-path directions)]
    (into (last (distinc-house santa))
          (last (distinc-house robot)))))


(comment
  ;v1
  (count (nth (distinc-house input) 2))
  ;v2
  (count (santa-and-robot-path input)))
