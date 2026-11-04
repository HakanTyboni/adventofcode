(ns year-2015.day-04.solution
  (:require [clojure.string :as str]))
(import 'java.security.MessageDigest
        'java.math.BigInteger)

(def input (slurp "year_2015/day_04/input.txt"))


(def digest (MessageDigest/getInstance "MD5"))

(defn md5 [text]
  (let [hash (.digest digest (.getBytes text "UTF-8"))]
    (format "%032x" (BigInteger. 1 hash))))


(defn lowest-hash [salt, target-prefix]
  
  (loop [n 1]
    (if (str/starts-with? (md5 (str salt n)) target-prefix) 
      n
      (recur (inc n))))
  )



;(str/starts-with? "abcdef" "abc")

(comment
  

  ;part 1
  (lowest-hash "yzbqklnj" "00000")
  
  ;part 2
  (time (lowest-hash "yzbqklnj" "000000")) 
  
  )
