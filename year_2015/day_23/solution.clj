(ns year-2015.day-23.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (str/replace (slurp "year_2015/day_23/input.txt") "," "")))

(defn run [input register]
  (loop [i   0
         acc register]
    


    (print i "-->")
    (if (< i (count input))
      (let [parts  (str/split (nth input i) #" ")
            offset (parse-long (last parts))
            [next-i new-acc]
            (condp = (first parts)
              "hlf" [(inc i) (update acc (keyword (second parts)) quot 2)]
              "tpl" [(inc i) (update acc (keyword (second parts)) * 3)]
              "inc" [(inc i) (update acc (keyword (second parts)) inc)]
              "jmp" [(+ i offset) acc]
              "jie" [(if (even? ((keyword (second parts)) acc)) (+ i offset) (inc i)) acc]
              "jio" [(if (= 1 ((keyword (second parts)) acc)) (+ i offset) (inc i)) acc])]
        (recur next-i new-acc))
      acc)))


(comment

  ;part 1
  (run input {:a 0 :b 0})

  ;part 2
  (run input {:a 1 :b 0})

  ;
  )