(ns hello-clojure.core
  (:gen-class))

(defn saudacao
  "Retorna uma saudação para `nome`."
  [nome]
  (str "Olá, " nome "!"))

(defn -main
  "Ponto de entrada do `lein run`."
  [& args]
  (println (saudacao (or (first args) "mundo"))))

;; Bloco para experimentar no REPL: coloque o cursor numa expressão
;; e aperte Alt+Enter (o resultado aparece ao lado da linha).
(comment
  (saudacao "Pedro")
  (map saudacao ["Ana" "Bia" "Caio"])
  (+ 1 2 3)
  (-main "REPL"))

(saudacao "Pedro Test")