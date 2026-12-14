(ns hello-clojure.namespaces
  (:require [clojure.string :refer [capitalize split]]))

(defn -main
  []
  (println (capitalize "hola"))
  (def splitedWords (split "hola mundo" #" "))
  (println (first splitedWords))
  (println (second splitedWords)))

(-main)