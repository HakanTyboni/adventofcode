(ns year-2015.day-07.solution
  (:require [clojure.string :as str]))


(def input (str/split-lines (slurp "year_2015/day_07/input.txt")))


(defn parse-parent-type [s]
  (if (re-matches #"\d+" s)
    (Integer/parseInt s)
    s))


(defn get-parents [str-parts]

  (cond
    (= "AND" (second str-parts)) {:parents [(parse-parent-type (first str-parts)) (nth str-parts 2)]}
    (= "OR" (second str-parts))  {:parents [(first str-parts) (nth str-parts 2)]}
    (= "NOT" (first str-parts)) {:parents [(second str-parts)]}
    (= "LSHIFT" (second str-parts)) {:parents [(first str-parts)]}
    (= "RSHIFT" (second str-parts)) {:parents [(first str-parts)]}
    :else
    (let [value (first str-parts)]
      (cond 
        (re-matches #"\d+" value)   {:parents [(Integer/parseInt value)]}
        (re-matches #"[a-z]+" value) {:parents [value]}))))


;;todo fix
(defn get-value [str-parts]
  (let [value (first str-parts)]
    (if (and (= 3 (count str-parts))
             (re-matches #"\d+" value))
      {:value (Integer/parseInt value)}
      nil)))

(defn get-operation [str-parts]
  (cond
    (= "AND" (second str-parts)) {:operation "AND"}
    (= "OR" (second str-parts))  {:operation "OR"}
    (= "NOT" (first str-parts)) {:operation "NOT"}
    (= "LSHIFT" (second str-parts)) {:operation "LSHIFT" :shift (Integer/parseInt (nth str-parts 2))}
    (= "RSHIFT" (second str-parts)) {:operation "RSHIFT" :shift (Integer/parseInt (nth str-parts 2))}))

(defn run-op [me, parents]
  (println me, parents)
  (cond
    (= (:operation me) "AND")    (bit-and (first parents) (second parents))
    (= (:operation me) "OR")     (bit-or (first parents) (second parents))
    (= (:operation me) "NOT")    (bit-and (bit-not (first parents)) 0xFFFF)
    (= (:operation me) "LSHIFT") (bit-and (bit-shift-left (first parents) (me :shift)) 0xFFFF)
    (= (:operation me) "RSHIFT") (unsigned-bit-shift-right (first parents) (me :shift))
    ;;uggly fix
    (= (count parents) 1)  (first parents)))




(defn has-value? [m k]
  (or (integer? k)
      (some? (get-in m [k :value]))))

(defn parent-values [acc nod]
  (map (fn [parent]
         (if (integer? parent)
           parent
           (get-in acc [parent :value])))
       (:parents nod)))


(defn set-value-loop [le-map]
  (reduce-kv
   (fn [acc namn nod]
     (if (or (has-value? acc namn)
             (not (every? (fn [parent] (has-value? acc parent))
                          (:parents nod))))
       acc
       (let [parents-values (parent-values acc nod)]
         (println namn (:parents nod) parents-values)
         (assoc-in acc [namn :value] (run-op nod parents-values)))))
   le-map
   le-map))

(defn resultat [start-map]
  (prn "INNAN:" start-map)    
  (loop [current-map start-map]
    (let [new-map (set-value-loop current-map)]
      (if (= new-map current-map)
        current-map
        (recur new-map)))))



;part 2 replace b value
(defn change-input [line] 
  
  ;skip part 1
  (if (= "44430 -> b" line)
    "3176 -> b"
    line
    )
  )


(defn create-circuit [input]
  (apply merge
         (map
          (fn [line]
            (let [str-parts (str/split (change-input line) #" ")]
              {(last str-parts)
               (merge
                (get-operation str-parts)
                (get-parents str-parts)
                (get-value str-parts))}))
          input)))




(comment
  (resultat (create-circuit input))

  (get (resultat (create-circuit input)) "a")
  
  (resultat (resultat (resultat (resultat (create-circuit input)))))

  (def test-input
    ["123 -> x"
     "456 -> y"
     "x AND y -> d"
     "x OR y -> e"
     "x LSHIFT 2 -> f"
     "y RSHIFT 2 -> g"
     "NOT x -> h"
     "NOT y -> i"])

  

  (create-circuit test-input)

  (apply merge
         (map
          (fn [line]
            (let [str-parts (str/split line #" ")]
              {(last str-parts)
               (merge
                (get-operation str-parts)
                (get-parents str-parts)
                (get-value str-parts))}))
          input))



  (println input)
  )
