(ns year-2015.day-10.solution
  ;(:require [clojure.string :as str])
  ;
  )


(def start "1321131112")



(defn nr-of-digits-and-name [nr-str]
  (let [result (StringBuilder.)]
    (loop [chars (seq nr-str)
           value (first nr-str)
           cnt 0]
      (if (empty? chars)
        (str (.append result (str cnt value)))
        (let [current (first chars)]
          (if (not= value current)
            (do
              (.append result (str cnt value))
              (recur (rest chars) current 1))
            (recur (rest chars) value (inc cnt))))))))


(defn repeate-calls [start-value times]
  (loop [i 0
         value start-value]
    (if (= i times)
      value
      (recur (inc i) (nr-of-digits-and-name value)))))


(comment

  ;part 1
  (time (count (repeate-calls "1321131112" 40)))

  ;part 2
  (time (count (repeate-calls "1321131112" 50)))


;
  )