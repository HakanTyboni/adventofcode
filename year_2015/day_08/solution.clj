(ns year-2015.day-08.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2015/day_08/input.txt")))

;(def input (str/split-lines (slurp "year_2015/day_08/test.txt")))



(defn remve-escaped-back-slash [s]
  (loop [i 0
         cleard ""]
    (if (< i (dec (count s)))
      (if (and (= (nth s i) \\) (= (nth s (inc i)) \\))
        (recur (+ i 2) cleard)
        (recur (inc i) (str cleard (nth s i))))
      (str cleard (last s)))))

(defn ascii-count [str]  
  (* (count (re-seq #"(?<![\\])\\x[0-9A-Fa-f]{2}" (remve-escaped-back-slash str))) 2))

;do in ascii-count?
(defn back-slash-to-not-count [str]
  (loop [i 0
         back 0]
    (if (< i (count str))
      (if (= (nth str i) \\)
          (recur (+ i 2) (inc back))
        (recur (inc i) back))
      back)))



(defn part2 [str]  
  (+ (count str) (count (filter (fn [c] (= c \")) str)) (count (filter (fn [c] (= c \\)) str)) 2))


(defn stats [data]
  (map
   (fn [line]
     {:part2cars (part2 line) :chars (count line) :asText (- (count line) (ascii-count line) (back-slash-to-not-count  line) 2)})
   data)
  )


(defn result [data]
  (reduce (fn [acc {:keys [part2cars chars asText]}]
            (-> acc
                (update :char + chars)
                (update :text + asText)
                (update :part2cars + part2cars)
                (update :diff + (- chars asText))))
          {:part2cars 0 :char 0 :text 0 :diff 0}
          (stats data)))

(comment

  ;part 1
  (- (get (result input) :char) (get (result input) :text))
  ;part 2
  (- (get (result input) :part2cars) (get (result input) :char))
  
  )

  

