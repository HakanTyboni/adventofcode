(ns year-2015.day-06.solution
  (:require [clojure.string :as str]))


(def input (slurp "year_2015/day_06/input.txt"))

(defn lines-as-vec [data]
  (str/split-lines data))

(defn line-to-command [line, [toggle off on]]
  (let [numbers (mapv parse-long (re-seq #"\d{1,3}" line))
        command (cond
                  (str/starts-with? line "toggle") toggle
                  (str/starts-with? line "turn off") off
                  (str/starts-with? line "turn on") on)]
    [command numbers]))


(defn get-targeted-lamps [[start-x start-y end-x end-y]]
  (for [x (range (min start-x end-x) (inc (max start-x end-x)))
        y (range (min start-y end-y) (inc (max start-y end-y)))]
    [x y]))



(defn do-grid [file switch-options]
  (reduce (fn [grid command]
            (let [targeted-lamps (get-targeted-lamps (last command))]
              (reduce (fn [grid pos]
                        (assoc grid pos ((first command) (get grid pos 0))))
                      grid
                      targeted-lamps)))
          {}
          (mapv (fn [line]
                  (line-to-command line switch-options))
                (lines-as-vec file))))


;part 1 swtich // on off toggle                                                                            

(defn switch-function-part []
  [(fn [status] (not (= true status)))
   (fn [_] false)
   (fn [_] true)]
  )

;part 1 swtich // brightnes

(defn switch-function-part2 []
  [(fn [bright] (+ bright 2))
   (fn [bright] (max 0 (dec bright)))
   (fn [bright] (inc bright))])




(comment
  ;part 1
  (count (filter true? (vals (do-grid input (switch-function-part)))))

  ;part 2
  (reduce + (vals (do-grid input (switch-function-part2))))

  )
