(ns hello-clojure.functions)


(def increment (fn [x] (+ x 1)))

(defn increment_set
  [x]
  (map increment x))

(increment_set '(1 2 3 4 5 10))
