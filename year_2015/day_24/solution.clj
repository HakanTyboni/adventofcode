(ns year-2015.day-24.solution
  (:require [clojure.string :as str]
            [clojure.set :as set]))



(def input (sort > (mapv Integer/parseInt (str/split-lines (slurp "year_2015/day_24/input.txt")))))


(defn divide-by-weight [target-weight items total selected]
  (loop [remaining items
         results #{}]

     (if (empty? remaining)
      results
      (let [value (first remaining)
            new-total (+ total value)
            new-selected (conj selected value)

            inner-results
            (cond
              (= new-total target-weight) #{new-selected} ;correct add this
              (< new-total target-weight)
              (divide-by-weight target-weight (rest remaining)
                             new-total
                             new-selected)
              :else #{})]

        (recur (rest remaining)
               (into results inner-results))))))



(defn find-best-space-and-quantum [allez-package]
  (first
   (sort-by (fn [x]
              [(count x)
               (reduce *' x)])
            allez-package)))


(comment


  ; dived to pars of
  (/ (reduce + input) 3)


  ;part 1 quantum -> 10723906903  
  (time
   (reduce *
           (find-best-space-and-quantum
            (divide-by-weight
             (/ (reduce + input) 3)
             input
             0
             #{}))))


  ;part 2 -> 74850409
  (time
   (reduce *
           (find-best-space-and-quantum
            (divide-by-weight
             (/ (reduce + input) 4)
             input
             0
             #{}))))




  ;
  )


