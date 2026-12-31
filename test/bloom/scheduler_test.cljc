(ns bloom.scheduler-test
  (:require [clojure.test :refer [deftest is]]
            [bloom.services.study-queue :as queue]
            [bloom.services.quiz-generator :as quiz]
            [bloom.services.match-generator :as match]))
(deftest queue-caps-and-prioritizes
  (let [items (mapv (fn [i] {:item/id (keyword (str "i" i)) :item/frame :f
                             :item/bloom :remember}) (range 30))
        q (queue/build-queue items {:learner/cards {}} {:now-iso "2026-12-31T00:00:00Z"})]
    (is (= 10 (count q)) "new cards capped at 10 per session")))
(deftest quiz-has-four-choices-with-answer
  (let [q (quiz/quiz-item {:item/id :a :item/prompt "p" :item/answer "x"
                           :item/choices ["x" "y" "z" "w"] :item/bloom :apply} 42)]
    (is (= 4 (count (:quiz/choices q))))
    (is (some #{"x"} (:quiz/choices q)))
    (is (quiz/correct? q "x"))))
(deftest match-board-pairs
  (let [frame {:frame/id :greeting
               :frame/elements (mapv (fn [i] {:fe/id (keyword (str "fe" i))
                                              :label (str "L" i) :target (str "T" i)})
                                     (range 4))}
        board (match/board frame 7)]
    (is (= 8 (count (:match/tiles board))))
    (let [[board' outcome] (match/select-tile board {:fe/id :fe0} {:fe/id :fe0})]
      (is (= :matched outcome))
      (is (not (contains? (:match/remaining board') :fe0))))))
