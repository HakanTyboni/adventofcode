(ns year-2015.day-18.solution
  (:require [clojure.string :as str]))

;(def input (str/split-lines (slurp "year_2015/day_18/input.txt")))
;(def board (mapv vec (str/split-lines (slurp "year_2015/day_18/input.txt"))))

(def board (mapv vec (str/split-lines (slurp "year_2015/day_18/input.txt"))))

;(def board2 (mapv vec (partition 100 (range 1 (* 100 100)))))

(defn get-neighbors [board row col]
  (for [i (range 0 9) :when (not (= i 4))]
    (= \#
       (get-in board [(+ (- row 1) (quot i 3))
                      (+ (- col 1) (mod i 3))]))))

(defn turn-on? [current, neighbors]
  (or
   (and (= current \#) (contains? #{2 3} (count (filter #(= true %) neighbors))))
   (and (= current \.) (=  (count (filter #(= true %) neighbors)) 3))))

(defn switch [board] 
  (mapv (fn [r row]
          (mapv (fn [c v]
                  (if (= true (turn-on? v (get-neighbors board r c)))
                    \#
                    \.))
                (range) row))
        (range) board))


(defn repeate-calls [board times]
  (loop [i 0
         value board]
    (if (= i times)
      value
      (recur (inc i) (switch value)))))


;part 2
(defn turn-on-stuck-lights [board] 
  (-> board
      (assoc-in [0 0] \#)
      (assoc-in [0 (dec (count board))] \#)
      (assoc-in [(dec (count board)) 0] \#)
      (assoc-in [(dec (count board)) (dec (count board))] \#)))


(defn repeate-calls-part2 [board times]
  (loop [i 0
         value board]
    (if (= i times)
      (turn-on-stuck-lights value)
      (recur (inc i) (switch (turn-on-stuck-lights value))))))


(comment 
  
  ;part 1 (1061)
  (let [le-board (repeate-calls board 100)]
    (reduce (fn [a data] 
              (+ a (count (filter #(= \# %) data)))) 0 le-board))

  ;part 2 (1006)
  (let [le-board (repeate-calls-part2 board 100)]
    (reduce (fn [a data]
              (+ a (count (filter #(= \# %) data)))) 0 le-board)
    )


  (doseq [row (turn-on-stuck-lights board)]
    (println row))
  ;
  )
