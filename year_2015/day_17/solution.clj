(ns year-2015.day-17.solution
  (:require [clojure.string :as str]))


(def containers
  [50 44 11 49 42 46 18 32 26 40 21 7 18 43 10 47 36 24 22 40])


(defn- get-combos [containers]
  (for [combos-binary (range (bit-shift-left 1 (count containers)))]
    (reduce
     (fn [result [i item]]
       (if (bit-test combos-binary i)
         (conj result item)
         result))
     []
     (map-indexed vector containers))))


(defn- count-combo [stuff]
  (reduce (fn [acc getsum]
            (if (= 150 (reduce + getsum))
              (conj acc (count getsum))
              acc)) [] stuff))



(comment

  ;part 1
  (count
   (count-combo (get-combos containers)))



  ;part 2

  (let [min-containers (apply min (count-combo (get-combos containers)))]
    (count (filter #(= min-containers %) (count-combo (get-combos containers)))))

  ;
  )
