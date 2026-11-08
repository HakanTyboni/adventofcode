(ns year-2015.day-12.solution
  (:require [clojure.string :as str]
            [clojure.data.json :as json]))

(def input (slurp "year_2015/day_12/input.json"))


(def data (json/read-str input :key-fn keyword))

(defn find-values [data]
  (cond
    (map? data) (if (some #(= "red" %) (vals data))
                  []
                  (mapcat find-values (vals data)))
    (coll? data) (mapcat find-values data)
    (number? data) [data]
    :else []))

(comment

  ;part 1
  (reduce +  (filter number? (tree-seq coll? seq data)))

  ;part 2
  (reduce + (find-values data))




  (find-values data)
  ;
  )
