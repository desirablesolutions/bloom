(ns bloom.pack-test
  (:require [clojure.test :refer [deftest is]]
            [bloom.schema.pack :as pack]
            [bloom.security.path-guard :as path-guard]))
(deftest manifest-validates
  (is (:valid? (pack/validate-manifest
                {:pack/id :spanish-basics
                 :frames [{:id :greeting :path "frames/greeting.edn" :sha256 "abc"}]}))))
(deftest path-guard
  (is (path-guard/safe-path? "frames/greeting.edn"))
  (is (not (path-guard/safe-path? "../etc/passwd")))
  (is (not (path-guard/safe-path? "/abs/path"))))
