(ns year-2015.day-13.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2015/day_13/input.txt")))





(defn permutations [items]
  (if (empty? items)
    (list (list))
    (mapcat (fn [x]
              (map (fn [rest-perm] (cons x rest-perm))
                   (permutations (remove (fn [y] (= y x)) items))))
            items)))

;skipp reverced
(defn unique-permutations [items]
  (filter (fn [p] (neg? (compare (first p) (last p))))
          (permutations items)))



(defn all-hapiness-pair [input]
  (reduce (fn [hapiness line]
            (let [parts (str/split line #" ")
                  neighbor-left  (str (first parts) ".")
                  negative (= "lose" (nth parts 2))
                  score    (Integer/parseInt (nth parts 3))
                  neighbor-right (last parts)]
              (assoc hapiness
                     [neighbor-left neighbor-right]
                     (if negative (* score -1) score))))
          {}
          input))


(defn get-happiness [neighbor-left neighbor-right hapiness-pair]

  (println hapiness-pair)

  (+ (get hapiness-pair [neighbor-left neighbor-right]) (get hapiness-pair [neighbor-right neighbor-left]))
  ;
  )



(defn calc-hapiness [tables hapiness-pair]
  (reduce (fn [results [id neighbors]]
            (let [hapiness
                  (reduce (fn [acc [current next]]
                            (+ acc (get-happiness current next hapiness-pair)))
                          0
                          (partition 2 1 neighbors))]
              (conj results [id hapiness])))
          []
          (map-indexed vector
                       (map (fn [neighbor]
                              (concat neighbor [(first neighbor)]))
                            tables))))


(defn all-neighbor [input]
  (distinct
   (mapcat (fn [line]
             (let [parts (str/split line #" ")]
               [(str (first parts) ".") (last parts)]))
           input)))

(defn input-with-me [input]
  (concat input (reduce (fn [acc value]
                          (conj acc
                                (format "Me would gain 0 happiness units by sitting next to %s" value)
                                (format "%s would gain 0 happiness units by sitting next to Me." (subs value 0 (dec (count value))))))
                        []
                        (all-neighbor input)))
  ;
  )

(comment

  (calc-hapiness
   (unique-permutations (all-neighbor input))
   (all-hapiness-pair input))

  (calc-hapiness (unique-permutations (all-neighbor input)) (all-hapiness-pair input))
  (all-hapiness-pair input)


  ;part 1
  (str "most hapiness " (second
                         (apply max-key second
                                (calc-hapiness
                                 (unique-permutations (all-neighbor input))
                                 (all-hapiness-pair input)))))





  ;part 2 add your self
  (str "most hapiness with me" (second
                                (apply max-key second
                                       (calc-hapiness
                                        (unique-permutations (all-neighbor (input-with-me input)))
                                        (all-hapiness-pair (input-with-me input))))))


  ;
  )
