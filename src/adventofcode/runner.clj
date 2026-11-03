(ns adventofcode.runner
  "Laddar YYYY/D/solution.clj och kör lösningar eller tester.
  Filerna laddas med load-file, eftersom namespace-namnen
  (adventofcode.2015.1) inte motsvarar sökvägen (2015/1/)."
  (:refer-clojure :exclude [test])
  (:require [adventofcode.util :as u]
            [clojure.java.io :as io]
            [clojure.test :as t]))

(defn load-day! [year day]
  (let [f (u/solution-file year day)]
    (when-not (.exists f)
      (throw (ex-info (str "Hittar inte " f) {:year year :day day})))
    (load-file (str f))
    (u/year+day->ns year day)))

(defn- timed [f]
  (let [start (System/nanoTime)
        res   (f)]
    [res (/ (- (System/nanoTime) start) 1e6)]))

(defn run
  "Kör part1/part2 (om de finns) mot input.  clj -X:run :year 2015 :day 1
  Finns en parse-funktion körs input genom den först."
  [{:keys [year day]}]
  (let [ns-sym (load-day! year day)
        f      #(some-> (ns-resolve ns-sym %) deref)
        parse  (or (f 'parse) identity)
        data   (parse (f 'input))
        parts  (filter f ['part1 'part2])]
    (when (empty? parts)
      (println (str ns-sym ": inga part1/part2 definierade än")))
    (doseq [part parts]
      (let [[res ms] (timed #((f part) data))]
        (printf "%d/%d %s: %s  (%.1f ms)%n" year day part (pr-str res) ms)
        (flush)))))

(defn- all-days
  "Alla [år dag] som har en solution.clj, sorterade."
  []
  (sort
   (for [ydir  (.listFiles (io/file "."))
         :when (re-matches #"\d{4}" (.getName ydir))
         ddir  (.listFiles ydir)
         :when (re-matches #"\d+" (.getName ddir))
         :when (.exists (io/file ddir "solution.clj"))]
     [(parse-long (.getName ydir)) (parse-long (.getName ddir))])))

(defn test
  "Kör tester.  clj -X:test [:year 2015] [:day 1]"
  [{:keys [year day]}]
  (let [days    (filter (fn [[y d]] (and (or (nil? year) (= y year))
                                         (or (nil? day) (= d day))))
                        (all-days))
        nses    (mapv (fn [[y d]] (load-day! y d)) days)
        summary (apply t/run-tests nses)]
    (when (pos? (+ (:fail summary) (:error summary)))
      (System/exit 1))
    summary))
