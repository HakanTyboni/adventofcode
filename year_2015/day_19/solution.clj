(ns year-2015.day-19.solution
  (:require [clojure.set :as set])
  (:require [clojure.string :as str]))

(def input (str/split-lines (slurp "year_2015/day_19/input.txt")))



(def replacements

  [{"Al" "ThF"}
   {"Al" "ThRnFAr"}
   {"B" "BCa"}
   {"B" "TiB"}
   {"B" "TiRnFAr"}
   {"Ca" "CaCa"}
   {"Ca" "PB"}
   {"Ca" "PRnFAr"}
   {"Ca" "SiRnFYFAr"}
   {"Ca" "SiRnMgAr"}
   {"Ca" "SiTh"}
   {"F" "CaF"}
   {"F" "PMg"}
   {"F" "SiAl"}
   {"H" "CRnAlAr"}
   {"H" "CRnFYFYFAr"}
   {"H" "CRnFYMgAr"}
   {"H" "CRnMgYFAr"}
   {"H" "HCa"}
   {"H" "NRnFYFAr"}
   {"H" "NRnMgAr"}
   {"H" "NTh"}
   {"H" "OB"}
   {"H" "ORnFAr"}
   {"Mg" "BF"}
   {"Mg" "TiMg"}
   {"N" "CRnFAr"}
   {"N" "HSi"}
   {"O" "CRnFYFAr"}
   {"O" "CRnMgAr"}
   {"O" "HP"}
   {"O" "NRnFAr"}
   {"O" "OTi"}
   {"P" "CaP"}
   {"P" "PTi"}
   {"P" "SiRnFAr"}
   {"Si" "CaSi"}
   {"Th" "ThCa"}
   {"Ti" "BP"}
   {"Ti" "TiTi"}
   {"e" "HF"}
   {"e" "NAl"}
   {"e" "OMg"}])


(def le-string "CRnCaSiRnBSiRnFArTiBPTiTiBFArPBCaSiThSiRnTiBPBPMgArCaSiRnTiMgArCaSiThCaSiRnFArRnSiRnFArTiTiBFArCaCaSiRnSiThCaCaSiRnMgArFYSiRnFYCaFArSiThCaSiThPBPTiMgArCaPRnSiAlArPBCaCaSiRnFYSiThCaRnFArArCaCaSiRnPBSiRnFArMgYCaCaCaCaSiThCaCaSiAlArCaCaSiRnPBSiAlArBCaCaCaCaSiThCaPBSiThPBPBCaSiRnFYFArSiThCaSiRnFArBCaCaSiRnFYFArSiThCaPBSiThCaSiRnPMgArRnFArPTiBCaPRnFArCaCaCaCaSiRnCaCaSiRnFYFArFArBCaSiThFArThSiThSiRnTiRnPMgArFArCaSiThCaPBCaSiRnBFArCaCaPRnCaCaPMgArSiRnFYFArCaSiThRnPBPMgAr")


(defn run-machine [text pryl]
  (vec (distinct (mapcat identity
                         (reduce  (fn [acc replacer]
                                    (let [[key value] (first replacer)]

                                      (if (str/includes? text key)

                                        (conj acc
                                              (loop [i 0
                                                     result []]
                                                (if (= i (count text))
                                                  result
                                                  (if (str/starts-with? (subs text  i (min (count text) (+ i (count key)))) key)
                                                    (recur (inc i) (conj result (str (subs text 0 i) value (subs text (+ (count key) i)))))
                                                    (recur (inc i) result)))))
                                        acc))) [] pryl)))))



(defn solve-part-2
  [code-str replacements]
  (let [flipp (for [m replacements
                    [k v] m]
                [v k])]
    (loop [code-str code-str
           steps 0]
      (let [[new-code-str steps]
            (reduce (fn [[mol inner-step] [v k]]
                      (let [next-mol (str/replace-first mol v k)]
                        (if (not= next-mol mol)
                          [next-mol (inc inner-step)]
                          [mol inner-step])))
                    [code-str steps]
                    flipp)]
        (cond
          (= new-code-str "e")
          steps

          (= new-code-str code-str)
          (do (println "Fastnade på:" code-str) nil)
          :else
          (recur new-code-str steps))))))


(comment
  
  ;part 1 (get branches) 509 
  (count
   (run-machine le-string replacements))


  ;part 2 195
  (solve-part-2 le-string replacements)



  ;
  )