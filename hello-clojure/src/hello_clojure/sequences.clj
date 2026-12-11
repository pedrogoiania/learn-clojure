(ns hello-clojure.sequences)

(defn Seq
  []
  (def colors ["red" "blue" "green"])
  (println colors)

  (println (cons "yellow" colors))
  (println (cons colors "yellow"))

  (println (conj colors))
  (println (conj colors "yellow"))
  (println (conj colors ["yellow"]))

  (println (first colors))
  (println (second colors))
  (println (last colors))

  (println (concat colors (seq ["black" "white"])))

  (println (distinct (seq [1 2 3 4 2 3 6 7 8 3])))

  (println (reverse colors))

  (println (sort > (seq [1 2 3 5 4 3 2 6]))))

(Seq)