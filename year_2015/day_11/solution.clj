(ns year-2015.day-11.solution
  ;(:require [clojure.string :as str])
  )

(def input "vzbxkghb")


(defn pair-counts [pwd]
  (count
   (distinct
    (:paired
     (reduce (fn [{:keys [prev paired]} c]
               (if (and (= prev c) (not= paired c))
                 {:prev nil :paired (conj paired c)}
                 {:prev c :paired paired}))
             {:prev nil :paired []}
             pwd)))))

(defn contain-ladder-abc? [pwd]
  (boolean
   (some (fn [c]
           (= (first c)
              (- (second c) 1)
              (- (last c) 2)))
         (partition 3 1 (mapv int pwd)))))

(defn no-invalid-letters? [pwd]
  (not (re-find #"[iol]" pwd)))

(defn valid-password? [pwd]
  (and (> (pair-counts pwd) 1)
       (contain-ladder-abc? pwd)
       (no-invalid-letters? pwd)))

(defn chars-to-update [pwd]
  (reverse
   (reduce (fn [acc c]
             (if (< c (int \z))
               (reduced (conj acc (+ 1 c)))
               (conj acc (int \a))))
           []
           (vec (reverse (mapv int pwd))))))

(defn next-password [pwd]
  (let [original (vec (mapv int pwd))
        update-last (chars-to-update pwd)]

    ;(println original update-last)

    (apply str (map char (into (subvec original 0 (- (count original) (count update-last))) update-last))))

  ;
  )


(defn find-next-valid-password [pwd]
  (loop [p (next-password pwd)]
    (if (valid-password? p)
      p
      (recur (next-password p)))))





(comment

  ;part 1
  (find-next-valid-password "vzbxkghb")

  ;part 2
  (find-next-valid-password (find-next-valid-password "vzbxkghb"))
  ;vzcaabcc

  ;
  )
