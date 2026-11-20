(ns year-2015.day-21.solution
  (:require [clojure.string :as str]
            [clojure.data.json :as json]))

(def weapons
  [{:name "Dagger"     :cost 8  :damage 4 :armor 0}
   {:name "Shortsword" :cost 10 :damage 5 :armor 0}
   {:name "Warhammer"  :cost 25 :damage 6 :armor 0}
   {:name "Longsword"  :cost 40 :damage 7 :armor 0}
   {:name "Greataxe"   :cost 74 :damage 8 :armor 0}])

(def armors
  [{:name "Leather"    :cost 13  :damage 0 :armor 1}
   {:name "Chainmail"  :cost 31  :damage 0 :armor 2}
   {:name "Splintmail" :cost 53  :damage 0 :armor 3}
   {:name "Bandedmail" :cost 75  :damage 0 :armor 4}
   {:name "Platemail"  :cost 102 :damage 0 :armor 5}])

(def
  rings
  [{:name "Damage +1"  :cost 25  :damage 1 :armor 0}
   {:name "Damage +2"  :cost 50  :damage 2 :armor 0}
   {:name "Damage +3"  :cost 100 :damage 3 :armor 0}
   {:name "Defense +1" :cost 20  :damage 0 :armor 1}
   {:name "Defense +2" :cost 40  :damage 0 :armor 2}
   {:name "Defense +3" :cost 80  :damage 0 :armor 3}])

(def boss '({:gears [{:armor 2, :cost 0, :damage 8, :name "defalut"}],:hp 109}))


(defn battle [gamer boss]
  (loop [boss-hp (- (:hp boss) (max (- (:damage gamer) (:armor boss)) 1))
         gamer-hp (:hp gamer)
         steps 0]
    (if (and (> boss-hp 0) (> gamer-hp 0))
      (recur (- boss-hp (max (- (:damage gamer) (:armor boss)) 1)) (- gamer-hp (max (- (:damage boss) (:armor gamer)) 1)) (inc steps))
      [:boss-hp boss-hp :steps steps :gamer-alive (> gamer-hp 0) :gamer-hp gamer-hp])))


(defn get-stats [player]
  (for [x  (range 5)
        y  (range 6)
        z  (range 7)
        z2 (range 7)
        :when (not (and (= z z2) (not= z 6)))]
    (merge player
           {:gears (filterv some? [(get weapons x) (get armors y) (get rings z) (get rings z2)])})))


(defn games [players boss]
  (for [{boss-hp :hp boss-gears :gears} boss
        :let [boss-damage (reduce + (map :damage boss-gears))
              boss-cost   (reduce + (map :cost boss-gears))
              boss-armor  (reduce + (map :armor boss-gears))
              boss-gear   (distinct (map :name boss-gears))]
        {:keys [hp gears]} players
        :let [damage (reduce + (map :damage gears))
              cost   (reduce + (map :cost gears))
              armor  (reduce + (map :armor gears))
              gear   (distinct (map :name gears))]]
    (merge (apply hash-map (battle {:hp hp :damage damage :armor armor}
                                   {:hp boss-hp :damage boss-damage :armor boss-armor}))
           {:damage damage :cost cost :armor armor :gear gear
            :boss-damage boss-damage :boss-cost boss-cost
            :boss-armor boss-armor :boss-gear boss-gear})))
(comment

  (get-stats {:hp 100})


  (games (get-stats {:hp 100}) boss)


  ;part 1 ; :cost 111,
  (time
   (->> (games (get-stats {:hp 100}) boss)
        (filter :gamer-alive)
        (sort-by :cost)
        first))


  ;part 2 /// ah det var inte boss som köpte utan gamer
  (time
   (->> (games (get-stats {:hp 100}) boss)
        (remove :gamer-alive)
        (sort-by :cost >)
        first))








  ;
  )
