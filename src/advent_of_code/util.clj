(ns advent-of-code.util
  "Gemensamma hjälpfunktioner: input och vanlig parsning."
  (:refer-clojure :exclude [ints])
  (:require [clojure.java.io :as io]
            [clojure.string :as str])
  (:import (java.net URI)
           (java.net.http HttpClient HttpRequest HttpResponse$BodyHandlers)
           (java.time ZoneOffset ZonedDateTime)))

;; ---------------------------------------------------------------------------
;; År/dag <-> namespace <-> mapp
;;   year-2015.day-01.solution  <->  year_2015/day_01/solution.clj

(defn pad2 [n] (format "%02d" n))

(defn ns->year+day [ns-sym]
  (let [[_ y d] (re-matches #"year-(\d{4})\.day-(\d+)\.solution" (str ns-sym))]
    (when y [(parse-long y) (parse-long d)])))

(defn year+day->ns [year day]
  (symbol (str "year-" year ".day-" (pad2 day) ".solution")))

(defn day-dir [year day]
  (io/file (str "year_" year) (str "day_" (pad2 day))))

;; ---------------------------------------------------------------------------
;; Hämta input från adventofcode.com
;; Session-cookie: miljövariabeln AOC_SESSION eller filen .aoc-session

(defn- session []
  (or (some-> (System/getenv "AOC_SESSION") str/trim not-empty)
      (let [f (io/file ".aoc-session")]
        (when (.exists f) (str/trim (slurp f))))
      (throw (ex-info "Ingen session-cookie: sätt AOC_SESSION eller skapa .aoc-session" {}))))

(defn- unlocked?
  "Pussel låses upp kl 00:00 EST (= 05:00 UTC)."
  [year day]
  (let [unlock (ZonedDateTime/of year 12 day 5 0 0 0 ZoneOffset/UTC)]
    (not (.isBefore (ZonedDateTime/now ZoneOffset/UTC) unlock))))

(defn- blank-file? [f]
  (or (not (.exists f)) (str/blank? (slurp f))))

(defn fetch!
  "Laddar ner input till year_YYYY/day_DD/input.txt om filen saknas eller är tom."
  [year day]
  (let [f (io/file (day-dir year day) "input.txt")]
    (when (blank-file? f)
      (when-not (unlocked? year day)
        (throw (ex-info (format "%d dag %d är inte upplåst än" year day) {})))
      (let [ua   (or (System/getenv "AOC_USER_AGENT") "aoc-clojure-tools")
            req  (-> (HttpRequest/newBuilder
                      (URI. (format "https://adventofcode.com/%d/day/%d/input" year day)))
                     (.header "Cookie" (str "session=" (session)))
                     (.header "User-Agent" ua)
                     (.GET)
                     (.build))
            resp (.send (HttpClient/newHttpClient) req (HttpResponse$BodyHandlers/ofString))]
        (when-not (= 200 (.statusCode resp))
          (throw (ex-info (str "Hämtning misslyckades: HTTP " (.statusCode resp))
                          {:body (.body resp)})))
        (io/make-parents f)
        (spit f (.body resp))
        (println "Hämtade" (str f))))
    f))

(defn read-input
  "Slurpar year_YYYY/day_DD/input.txt. Är filen tom försöker den först hämta input
  från adventofcode.com. Går det inte blir resultatet \"\"."
  [year day]
  (let [f (io/file (day-dir year day) "input.txt")]
    (when (blank-file? f)
      (try (fetch! year day)
           (catch Exception e
             (println (str "OBS: " f " är tom (" (ex-message e) ")")))))
    (if (.exists f) (str/trimr (slurp f)) "")))

(defmacro input
  "Slurpar input.txt bredvid filen som makrot används i.
  I year-2015.day-01.solution läses alltså year_2015/day_01/input.txt."
  []
  (let [[y d] (ns->year+day (ns-name *ns*))]
    (when-not y
      (throw (ex-info (str "Namespace " *ns* " ska heta year-YYYY.day-DD.solution") {})))
    `(read-input ~y ~d)))

;; ---------------------------------------------------------------------------
;; Parsning

(defn lines [s] (str/split-lines s))

(defn blocks
  "Delar upp i stycken separerade av tomma rader."
  [s]
  (str/split s #"\R\R+"))

(defn ints
  "Alla heltal (även negativa) i en sträng, som vektor."
  [s]
  (mapv parse-long (re-seq #"-?\d+" s)))

(defn grid
  "Rutnät som map {[rad kol] tecken}."
  [s]
  (into {}
        (for [[r line] (map-indexed vector (lines s))
              [c ch]   (map-indexed vector line)]
          [[r c] ch])))

;; ---------------------------------------------------------------------------
;; Koordinater [rad kol]

(def dirs4 [[-1 0] [0 1] [1 0] [0 -1]])
(def dirs8 [[-1 -1] [-1 0] [-1 1] [0 -1] [0 1] [1 -1] [1 0] [1 1]])

(defn v+ [[a b] [c d]] [(+ a c) (+ b d)])
(defn neighbors4 [p] (map #(v+ p %) dirs4))
(defn neighbors8 [p] (map #(v+ p %) dirs8))
(defn manhattan [[a b] [c d]] (+ (abs (- a c)) (abs (- b d))))
