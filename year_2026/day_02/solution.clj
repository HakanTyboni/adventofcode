(ns year-2026.day-02.solution
  (:require [clojure.string :as str]))

(def robot-program (slurp "year_2026/day_02/input.txt"))

(def atlas (cycle "roygbv"))


(defn find-result [atlas input]
  (loop [atlas (rest atlas)
         remaining-waypoints input
         steps 0]
    (let [current-point (first atlas)
          current-waypoint (first remaining-waypoints)]
      (cond
        (nil? current-waypoint)
        steps
        (= current-point current-waypoint)
        (recur (rest atlas) (rest remaining-waypoints) (inc steps))
        :else
        (recur (rest atlas) remaining-waypoints (inc steps))))))

 (def modified-program
  (let [occurences
        (->> robot-program
             (frequencies))]
    (apply str (concat
                (repeat (get occurences \r) "r")
                (repeat (get occurences \v) "v")
                (repeat (get occurences \b) "b")
                (repeat (get occurences \g) "g")                
                (repeat (get occurences \o) "o")))))

(comment
  
  ;part 1  3790
  (find-result atlas robot-program)

  ;part 2 6409
  (find-result atlas modified-program)
  
  )
