(ns user
  "Laddas automatiskt när REPL:en startar med :dev-aliaset."
  (:require [advent-of-code.runner :as runner]
            [advent-of-code.util :as u]))

(defn solve!
  "Laddar om och kör del 1 + 2 mot riktig input. (solve! 2015 1)"
  [year day]
  (runner/run {:year year :day day}))

(defn test!
  "Laddar om och kör testerna för en dag. (test! 2015 1)"
  [year day]
  (runner/test {:year year :day day}))

(defn fetch!
  "Hämtar input till year_YYYY/day_DD/input.txt. (fetch! 2015 1)"
  [year day]
  (u/fetch! year day))

(comment
  (solve! 2015 1)
  (test! 2015 1)

  ;; Lägg till ett bibliotek utan att starta om REPL:en (Clojure 1.12):
  ;; (clojure.repl.deps/add-lib 'org.clojure/core.logic)
  )
