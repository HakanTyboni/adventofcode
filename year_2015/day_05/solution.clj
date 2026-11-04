(ns year-2015.day-05.solution
  (:require [clojure.string :as str]))


(def input (slurp "year_2015/day_05/input.txt"))


(defn lines-as-vec [data]
  (str/split-lines data))

(defn contains-no-illegal-chars [str]
  (not (boolean (re-find (re-pattern "ab|cd|pq|xy") str))))

(defn has-nice-repetition [str]
  (boolean
   (some (fn [[a b]]
           (= a b))
         (partition 2 1 str))))

(defn has-this-number-vowels [s target]
  (>= (count (str/replace s #"[^aeiou]" ""))
     target))

(defn nice-string [str] 
  (and (contains-no-illegal-chars str)
       (has-nice-repetition str)
       (has-this-number-vowels str 3)))


;part 2

(defn at-least-twice [str]  
  (boolean  
  (let [pairs (partition 2 1 str)
        i-par (map-indexed vector pairs)] 
    (some (fn [[i pair]]
            (some (fn [[j other]]
                    (when (and (= pair other)
                               (> (Math/abs (- i j)) 1)) 
                      true))
                  i-par))
          i-par))))


(defn xyx-pattern [str]  
  (boolean
   (some (fn [xyx]
           (= (nth xyx 0) (nth xyx 2))          
           )
         (partition 3 1 str)
         )
   )
  )

(defn nice-string-part-2 [str]
  (and (at-least-twice str)
       (xyx-pattern str))
  )


(comment

  (reduce (fn [counter item]
            (if (nice-string item)
              (inc counter)
              counter))
          0
          (lines-as-vec input))
  ;part 2
    
  (reduce (fn [counter item]
            (if (nice-string-part-2 item)
              (inc counter)
              counter))
          0
          (lines-as-vec input))

  )



