(ns hello-clojure.destructing)

(defn Destruct
  []
  (def myVect [1 2 3 4])
  (let [[a b c] myVect] (println a b c))
  (let [[a b & rest] myVect] (println a b rest)))

(Destruct)