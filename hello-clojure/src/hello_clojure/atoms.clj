(ns hello-clojure.atoms)

(defn Atoms
  []
  (def amount (atom 100))
  (println @amount)

  (swap! amount inc)
  (println @amount)

  (reset! amount 200)
  (println @amount)

  (compare-and-set! amount 101 300)
  (println @amount)

  (compare-and-set! amount 200 300)
  (println @amount))

(Atoms)