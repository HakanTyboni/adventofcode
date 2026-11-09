(ns year-2015.day-16.solution
  (:require [clojure.string :as str]
            [clojure.test :refer [is]]
            [clojure.data :as data]))

(def input (str/split-lines (slurp "year_2015/day_16/input.txt")))



(defn- my-aunts
  {:test (fn []
           (is (= (my-aunts ["Sue 1: cars: 9, akitas: 3, goldfish: 0"
                             "Sue 2: akitas: 9, children: 3, samoyeds: 9"
                             "Sue 3: trees: 6, cars: 6, children: 4"])
                  {"Sue 1" {"cars" 9 "akitas" 3 "goldfish" 0}
                   "Sue 2" {"akitas" 9, "children" 3, "samoyeds" 9}
                   "Sue 3" {"trees" 6, "cars" 6, "children" 4}})))}
  [input]
  (reduce (fn [acc line]
            (assoc acc (first (str/split line #":"))
                   (reduce (fn [acc stuff]
                             (let [key-value (str/split (str/replace stuff #":" "") #" ")
                                   key (first key-value)
                                   value (Integer/parseInt (last key-value))]
                               (assoc acc key value)))
                           {}
                           (re-seq #"\p{L}+:\s+\d*" line))))
          {}
          input))




;uggly shold fix custom diff
(defn fix-cat-tree-pomeranians-goldfish [sue]
  
  (reduce-kv (fn [result k stuff]               
               (println "stuff:" stuff "type:" (type stuff))               
               (assoc result k 
                      (reduce-kv (fn [stuff-return k v]                      
                                   (println "-> k v " k v)
                                   (cond
                                     (and (= "cats" k) (> v 7))
                                     (assoc stuff-return k 7)

                                     (and (= "trees" k) (> v 3))
                                     (assoc stuff-return k 3)
                                     
                                     (and (= "pomeranians" k) (< v 3))
                                     (assoc stuff-return k 3)

                                     (and (= "goldfish" k) (< v 5))
                                     (assoc stuff-return k 5)

                                     :else
                                     (assoc stuff-return k v)
                                     
                                     )
                                   )
                                 {}
                                 stuff)
                      )
               ) {} sue)
  
  )


;borde bara skiva egen match
(defn diffs [target all-aunts]
  (into {} (map (fn 
                  [[namn sue]]
                  [namn (data/diff target sue)])
                all-aunts)))



(def target-aunts
  {"children" 3
   "cats" 7
   "samoyeds" 2
   "pomeranians" 3
   "akitas" 0
   "vizslas" 0
   "goldfish" 5
   "trees" 3
   "cars" 2
   "perfumes" 1}
  ;
  )

;Sue 373: pomeranians: 3, perfumes: 1, vizslas: 0

(comment


  ;part 1
  (apply min-key
         (fn [[_ [target-diff sue-diff _]]]
           (+ (count target-diff)
              (count sue-diff)))
         (diffs target-aunts (my-aunts input)))


  
  ;part 2
  (apply min-key
         (fn [[_ [target-diff sue-diff _]]]
           (+ (count target-diff)
              (count sue-diff)))
         (diffs target-aunts (fix-cat-tree-pomeranians-goldfish (my-aunts input))))



  (my-aunts input)
  (clojure.test/test-var #'my-aunts)

  ;
  )
