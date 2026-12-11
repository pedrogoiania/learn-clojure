(ns hello-clojure.loops)

(defn Loop
  []
  (println "\nloop")
  (loop [x 0]
    (when (< x 10)
      (println x)
      (recur (inc x)))))

(Loop)

(defn WhileDo
  [count]
  (println "\nwhiledo")
  (let [x (atom 0)]
    (while (< @x count)
      (println @x)
      (swap! x inc))))

(WhileDo 10)

(defn doSeq
  [seq]
  (println "doSeq: ")
  (doseq [x seq]
    (println (inc x))))

(doSeq [2,4,6,8,10])