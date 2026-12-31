(ns bloom.schema-test
  (:require [clojure.test :refer [deftest is]]
            [bloom.schema.program :as program]
            [bloom.schema.item :as item]))
(deftest program-validates
  (is (:valid? (program/validate {:program/id :bloom/bootstrap :program/version 1
                                  :routes [{:route/id :home}] :screens {:home {}}})))
  (is (not (:valid? (program/validate {})))))
(deftest item-validates
  (is (item/valid-item? {:item/id :x :item/bloom :remember
                         :item/prompt "p" :item/answer "a" :item/choices ["a" "b"]}))
  (is (not (item/valid-item? {:item/id :x :item/bloom :nope
                              :item/prompt "p" :item/answer "a" :item/choices ["b"]})))))
