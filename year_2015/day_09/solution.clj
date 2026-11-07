(ns year-2015.day-09.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2015/day_09/input.txt")))




(defn permutations [items]
  (if (empty? items)
    (list (list))
    (mapcat (fn [x]
              (map (fn [rest-perm] (cons x rest-perm))
                   (permutations (remove (fn [y] (= y x)) items))))
            items)))





(defn remove-reversed-permutations [items]
  (filter (fn [p] (neg? (compare (first p) (last p))))
          (permutations items)))




;distance set
(defn all-distance [input]
  (reduce (fn [distances line]
            (let [[from _ to _ distance] (clojure.string/split line #" ")]
              (assoc distances
                     #{from to}
                     (Integer/parseInt distance))))
          {}
          input))

(defn all-destinations [input]
  (distinct
   (mapcat (fn [line]
             (let [parts (clojure.string/split line #" ")]
               [(first parts) (nth parts 2)]))
           input)))

(defn get-distance [from to distances]
  (get distances #{from to}))


(defn set-distance-to-path [all-paths distances]
  (reduce (fn [results [id paths]]
            (let [distance
                  (reduce (fn [acc [current next]]
                            (+ acc (get-distance current next distances)))
                          0
                          (partition 2 1 paths))]
              (conj results [id distance])))
          []
          (map-indexed vector all-paths)))

(comment

  (def travels-and-distance  (set-distance-to-path
                              (remove-reversed-permutations (all-destinations input))  (all-distance input)))

  ;part 1
  (str "shortest distance " (second (apply min-key second travels-and-distance)))

  ;part 2
  (str "longest distance " (second (apply max-key second travels-and-distance)))
  ;
  )
