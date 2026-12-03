(ns year-2026.day-03.solution
  (:require [clojure.string :as str]))

(def input (->>
            (str/split-lines (slurp "year_2026/day_03/input.txt"))
            (map vec)
            (vec)))


(def input-test (->>
            (str/split-lines (slurp "year_2026/day_03/input-test.txt"))
            (map vec)
            (vec)))


(defn find-squares [input]
  
  (let [map-size (count input)]
    (for [x (range map-size)
          y (range map-size)
          :when (= (get-in input [x y]) \#) 
          size (range 1 (min (- map-size x) (- map-size y)))
          :when (and (= (get-in input [(+ size x) y]) \#)
                     (= (get-in input [x (+ size y)]) \#)
                     (= (get-in input [(+ size x) (+ size y)]) \#))]
      
      [x y size]))
  
  )


(defn find-squares-part-2 [input]

  (let [map-size (count input)]
    (for [x (range map-size)
          y (range map-size)
          :when (= (get-in input [x y]) \#)
          mod-x (range 1 (- map-size x))
          mod-y (range (- map-size y)) 
          :when (and 
                 (not (= mod-x mod-y 0))
                 (= (get-in input [(+ x mod-x) (+ y mod-y)]) \#)
                     (= (get-in input [(- x mod-y) (+ y mod-x)]) \#)
                     (= (get-in input [(+ (- x mod-y) mod-x) (+ y mod-x mod-y)]) \#))]

      [x y mod-x mod-y])))


(comment
  
  (count 
   (find-squares input))


  (count)
  (find-squares-part-2 input-test)

; #.###
; .##.#
; ##.##
; .#.#.
; .##.#



  [4 0] [(+ 4 2) (+ 0 4)] [(- 4 4) (+ 0 2)] [(+ (- 4 4) 2) (+ 0 2 4)]

  (get-in input [0 6])

  input
  )
