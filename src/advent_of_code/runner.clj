(ns advent-of-code.runner
  "Kör lösningar eller tester för year_YYYY/day_DD/solution.clj."
  (:refer-clojure :exclude [test])
  (:require [advent-of-code.util :as u]
            [clojure.java.io :as io]
            [clojure.test :as t]))

(defn load-day! [year day]
  (let [ns-sym (u/year+day->ns year day)]
    (require ns-sym :reload)
    ns-sym))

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
         :let  [[_ y] (re-matches #"year_(\d{4})" (.getName ydir))]
         :when y
         ddir  (.listFiles ydir)
         :let  [[_ d] (re-matches #"day_(\d+)" (.getName ddir))]
         :when (and d (.exists (io/file ddir "solution.clj")))]
     [(parse-long y) (parse-long d)])))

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
