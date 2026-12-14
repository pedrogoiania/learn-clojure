(ns hello-clojure.massa
  (:require [clojure.string :as str]))

; @todo
; apagar e fazer de novo sem usar o claude
; terminar completo com os valores retornando corretamente
; ordernar o array de paramatros de forma alfabética
; thread frist thread last map reduce filter macros
; 


(defn remove-path
  [path]
  (str/replace path #"./" ""))

(defn parse
  [cli-command]
  (let [[command-name & rest] (str/split cli-command #" " 2)
        rest-splited (str/split (first rest) #"-|--")
        rest-test ()
        rest-trimmed (->> rest-splited
                          (map str/trim)
                          (remove str/blank?))
        parameters (map #(str/split % #" ") rest-trimmed)
        parsed-command {:command (remove-path command-name) :parameters (sort-by count parameters)}] parsed-command)

  #_{:command "bday-party" :parameters [["-g" 10] ["--cake" "chocolat"] ["-b" true] ["--beer" "5"]]})

(parse "./bday-party -g 10 --cake chocolat -b --beer 5")


