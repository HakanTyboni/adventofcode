(ns year-2016.day-02.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2016/day_02/input.txt")))

(def pin-pad
  [[1 2 3]
   [4 5 6]
   [7 8 9]])

(def pin-pad-part2
  [[\. \. 1 \. \.]
   [\. 2 3 4 \.]
   [5 6 7 8 9]
   [\. "A" "B" "C" \.]
   [\. \. "D" \. \.]])



pin-pad-part2

;     1
;   2 3 4
; 5 6 7 8 9
;   A B C
;     D



;1985
(def test-input
  (str/split-lines
   "RUU\nDDDDL\nUULU\nDDDDDDDD"))




(defn move-up-down [grid current method]
  (cond
    (= method "UP")
    (let [new-row (max 0 (dec (current :row)))]
      (if (not= (get-in grid [new-row (current :col)]) \.)
        new-row
        (current :row)))

    (= method "DOWN")
    (let [new-row (min (dec (count grid)) (inc (current :row)))]
      (if (not= (get-in grid [new-row (current :col)]) \.)
        new-row
        (current :row)))
    
        (= method "LEFT")
      (let [new-col (max 0 (dec (current :col)))]
        (if (not= (get-in grid [(current :row) new-col]) \.)
          new-col
          (current :col)))
    
      (= method "RIGHT")
      (let [new-col (min (dec (count (nth grid (current :row)))) (inc (current :col)))]
        (if (not= (get-in grid [(current :row) new-col]) \.)
          new-col
          (current :col)))    
    
    ))


(defn get-pattern [input pin-pad start-pos]
  (reduce
   (fn [code pattern]
     (let [press
           (reduce (fn [press move]

                     ;TODO brake out move dont work on part 2 
                     (case move
                       ;\U (update press :row #(max 0 (dec %)))
                       ;\D (update press :row #(min (dec (count pin-pad)) (inc %)))
                       ;\L (update press :col #(max 0 (dec %)))
                       ;\R (update press :col #(min (dec (count (nth pin-pad (press :row)))) (inc %))
                       \U (assoc press :row (move-up-down pin-pad press "UP"))
                       \D (assoc press :row (move-up-down pin-pad press "DOWN"))                       
                       \L (assoc press :col (move-up-down pin-pad press "LEFT"))
                       \R (assoc press :col (move-up-down pin-pad press "RIGHT")))
                     ) (or (peek code) start-pos) pattern)]
       (conj code press))) [] input))




(defn pattern-to-code [list pin-pad]
  (reduce (fn [code row-col]
            (conj code (get-in pin-pad [(:row row-col) (:col row-col)])))
          [] list))



(comment

  ;part 1 -> 44558
  (pattern-to-code (get-pattern input pin-pad {:row 1 :col 1}) pin-pad)

  ;part 2 -> 5576C
  (pattern-to-code (get-pattern input pin-pad-part2 {:row 2 :col 0}) pin-pad-part2)

  ;;2 A 1 D

  (get-pattern input pin-pad-part2 {:row 2 :col 0}))
