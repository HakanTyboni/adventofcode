(ns year-2015.day-22.solution
  (:require [clojure.string :as str]))

(def boss {:hp 55 :damage 8 :armor 0})
(def player {:hp 50 :mana 500 :armor 0 :damage 0})

(defn isDead? [{:keys [hp]}]  
  (<= hp 0))

(def spells [{:name "Magic Missile" :cost 53 :damage 4}
             {:name "Drain" :cost 73 :damage 2 :heal 2}
             {:name "Shield" :cost 113 :damage 0 :armor 7 :turns 6}
             {:name "Poison" :cost 173 :damage 3 :turns 6}
             {:name "Recharge" :cost 229 :damage 0 :mana 101 :turns 5}])



(defn boss-attack [player boss]
  (update player :hp - (max (- (:damage boss) (:armor player)) 1)))

(defn player-attack [boss player]
  (update boss :hp - (max (- (:damage player) (:armor boss)) 1)))

(defn castable [player spellStack]
  (let [active (set (map :name spellStack))]
    (->> spells
         (remove #(contains? active (:name %)))
         (filter #(<= (:cost %) (:mana player))))))

(defn apply-effects [player boss spellStack]
  (loop [player    (assoc player :armor 0) ; remove buffs on init loop
         boss      boss
         spells    []
         remaining spellStack]
    (if (seq remaining)
      (let [{:keys [damage
                    heal
                    armor
                    turns
                    mana]
             :or   {turns 0}
             :as   spell} (first remaining)
            new-turns  (dec turns)
            new-player (cond-> player
                         heal  (update :hp + heal)
                         armor (update :armor + armor)
                         mana (update :mana + mana))
            new-boss   (cond-> boss                         
                         damage (update :hp - damage))
            new-spells (cond-> spells
                         (pos? new-turns) (conj (assoc spell :turns new-turns)))]
        (recur new-player new-boss new-spells (rest remaining)))
      [player boss spells])))




(defn cast-spell [player boss spellStack part2? spell]

  (if (contains? spell :turns)
    [
     (-> player
         (update :mana - (:cost spell))
          (cond-> part2? (update :hp dec))         
         ) 
     boss (conj spellStack spell)]
    [(-> player         
         (cond-> part2? (update :hp dec))
         (update :mana - (:cost spell))
         (update :hp + (:heal spell 0)))
     (player-attack boss {:damage (:damage spell)})
     spellStack]
    )  
  )


(declare battle)

(defn try-spell [player boss spellStack spent part2? spell] 
  (let [spent (+ spent (:cost spell))
        [player boss spellStack] (cast-spell player boss spellStack part2? spell)]
    (cond
      ;todo fixa 1500 från best so far
      (or (> spent 1500) (isDead? player))  nil
      (isDead? boss)  spent
      :else
      (let [[player boss spellStack] (apply-effects player boss spellStack)]  ;; bossens tur börjar
        (if (isDead? boss)
          spent
          (let [player (boss-attack player boss)]
            (if (isDead? player)
              nil
              (battle player boss spellStack spent part2?))))))))


(defn battle [player boss spellStack spent part2?]
  (let [[player boss spellStack] (apply-effects player boss spellStack)]
    (if (isDead? boss)
      spent
      (let [results (map #(try-spell player boss spellStack spent part2? %) (castable player spellStack))
            wins (remove nil? results)]
        (if (empty? wins)
          nil
          (apply min wins))))))


(comment

  (time
   (battle player boss [] 0 false))
  

  (time
   (battle player boss [] 0 true))


  ;
  )
