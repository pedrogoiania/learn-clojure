(ns hello-clojure.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [hello-clojure.core :refer [saudacao]]))

(deftest saudacao-test
  (testing "monta a saudação com o nome"
    (is (= "Olá, Ana!" (saudacao "Ana")))))
