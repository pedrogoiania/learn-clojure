(ns hello-clojure.cakecli
  (:require [clojure.string :as str]))

; (parse "./bday-party -g 10 --cake -b --beer 5")


(defn parse
  [command]
  (let [[striped-command args] (str/split command #" " 2)
        options (str/split args #"-|--")
        clean-options (filter #(not (str/blank? %)) options)

        final-options (->> clean-options
                           (map #(str/split % #" "))
                           (map #(cond (= 1 (count %)) (conj % "true") :else %))
                           sort
                           (into []))]

    {:striped-command (str/replace striped-command #"./" "")
     ; :args args
     ; :clean-options clean-options
     ; :options-with-values options-with-values
     ; :options-with-default options-with-default
     :final-options final-options}))

(parse "./bday-party -g 10 --cake -b --beer 5")
