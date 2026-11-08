(ns year-2015.day-14.solution
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2015/day_14/input.txt")))

(defn- number-flying-and-resting [sequence1 sequence2 n]
  (let [loops (quot n (+ sequence1 sequence2))
        leftover (mod  n (+ sequence1 sequence2))]
    {:flying (+ (* sequence1 loops) (min leftover sequence1))
     :resting (+ (* sequence2 loops) (if (> leftover sequence1) (- leftover sequence1) 0))}))

(defn- get-distance [input duration]
  (reduce (fn [acc line]
            (let [parts (str/split line #" ")
                  runner  (first parts)
                  speed   (Integer/parseInt (nth parts 3))
                  active  (Integer/parseInt (nth parts 6))
                  resting (Integer/parseInt (nth parts 13))
                  pattern (number-flying-and-resting active resting duration)]
              (conj acc {:runner runner
                         :speed speed
                         :active active
                         :resting resting
                         :pattern pattern
                         :distance (* speed (:flying pattern))}))) [] input))


;part 2
(defn- running? [s1 s2 n]
  (< (mod  (dec n) (+ s1 s2)) s1))

(defn- increase-travel [time runner]
  (if (running? (:active runner) (:resting runner) time) (:speed runner) 0))

(defn- runner-state [deers]
  (into {}
        (map (fn [deer]
               [(:runner deer) {:distance 0 :stars 0}])
             deers)))

(defn- add-distance [stars deers i]
  (into {}
        (map (fn [[runner data]]
               [runner (update data :distance + (increase-travel i (first (filter #(= runner (:runner %)) deers))))])
             stars)))

(defn- add-stars [state]
  (let [top-distance (apply max (map :distance (vals state)))]
    (update-vals state
                 (fn [data]
                   (if (= (:distance data) top-distance)
                     (update data :stars inc)
                     data)))))


(defn- race [deers duration]
  (loop [i 1
         state (runner-state deers)]
    (if (> i duration)
      state
      (recur (inc i)  (-> state (add-distance deers i) add-stars)))))





(comment

  ;(race (get-distance input 2503) 2503)

  ;part 1
  (select-keys
   (apply max-key :distance
          (get-distance input 2503))  [:runner :distance])

  ;part 2
  (apply max-key (fn [x] (:stars (val x))) (race (get-distance input 2503) 2503))



  ;
  )
