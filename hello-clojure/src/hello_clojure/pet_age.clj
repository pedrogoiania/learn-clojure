(ns hello-clojure.pet-age)

(def pet-ages {:cat 5 :dog 7 :fish 10})

(defn get-pet-age-in-human-age
  [pet-type human-age]
  (* (get pet-ages pet-type) human-age))

(comment
  (get-pet-age-in-human-age :cat 3)
  (get-pet-age-in-human-age :dog 5)
  (get-pet-age-in-human-age :fish 2)
  :end)