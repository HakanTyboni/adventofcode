(ns year-2015.day-01.solution)

(def input (slurp "year_2015/day_01/input.txt"))


(defn count-floors [floors]
  (- (count (filter (fn [c] (= c \()) floors))
     (count (filter (fn [c] (= c \))) floors))))


(comment
  (count-floors input))
