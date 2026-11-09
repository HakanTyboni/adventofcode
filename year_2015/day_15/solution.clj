(ns year-2015.day-15.solution
  (:require [clojure.string :as str])
  (:require [clojure.test :refer [is]]))

(def input (str/split-lines (slurp "year_2015/day_15/input.txt")))





(defn add-age
  {:test (fn []
           (is (= (add-age {:name "Anna" :age 30})
                  {:name "Anna" :age 32})))}
  [person]
  (update person :age inc))




(defn splits [nr groups]
  (if (= groups 1)
    [[nr]]
    (for [i (range (inc nr))
          more (splits (- nr i) (dec groups))]
      (into [i] more))))

;Sprinkles
;Butterscotch
;Chocolate
;Candy

; reminder // reminder 


(defn- recipy
  {:test (fn []
           (is (= (recipy ["Candy: capacity 0, durability -1, flavor 0, texture 5, calories 8"])
                  [["Candy" 0 -1 0 5 8]])))}
  [input]
  (reduce (fn [acc line]
            (let [parts (str/split (str/replace line #"[,:]" "") #" ")
                  ingredient (first parts)
                  capacity (Integer/parseInt (nth parts 2))
                  durability (Integer/parseInt (nth parts 4))
                  flavor (Integer/parseInt (nth parts 6))
                  texture (Integer/parseInt (nth parts 8))
                  calories (Integer/parseInt (last parts))]
              (conj acc [ingredient capacity durability flavor texture calories]))
            ;Candy: capacity 0, durability -1, flavor 0, texture 5, calories 8
            ) [] input))




(defn multiply-with-amount [amounts recipy]
  (map (fn [amount [_ & values]]
         (map #(* amount %) (take 5 values)))
       amounts
       recipy))


(defn filter-calories [data]    
  (if (<= (reduce + (map last data)) 500)
    (map butlast data)    
    (repeat 4 (repeat 4 0))
    )
  )
  

(comment

  ;part 1
  (let [ingredients (recipy input)]
    (apply max
           (map (fn [amount]
                  (->> (multiply-with-amount amount ingredients)

                       (filter-calories)

                       (apply map +)
                       (map #(max 0 %))
                       (reduce *)))
                (splits 100 4))))


  
  ;part 2 //filter calories
  (let [ingredients (recipy input)]
    (apply max
           (map (fn [amount]
                  (->> (multiply-with-amount amount ingredients)  
                       (filter-calories)  
                       (apply map +)
                       (map #(max 0 %))
                       (reduce *)))
                (splits 100 4))))


  (clojure.test/test-var #'recipy)




  ;
  )
