(ns year-2015.day-01.solution)

(def input (slurp "year_2015/day_01/input.txt"))


(defn count-floors [floors]
  (- (count (filter (fn [c] (= c \()) floors))
     (count (filter (fn [c] (= c \))) floors))))


;part 2
(defn find-basemant [floors]

  (+ 1 ;index 0 +1
     (first
      (reduce
       (fn [[index level] char]
         (let [level (if (= char \() (inc level) (dec level))]
           (if (= level -1)
             (reduced [index level])
             [(inc index) level])))
       [0 0]
       floors))))

(comment
  (find-basemant "()())")

  (count-floors input))
