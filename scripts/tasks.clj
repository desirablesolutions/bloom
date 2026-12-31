(ns tasks
  (:require [babashka.process :refer [shell]]
            [babashka.fs :as fs]))
(defn clean [] (fs/delete-tree "build/web") (fs/delete-tree ".dart_tool"))
(defn verify [] (shell "flutter" "analyze") (shell "clojure" "-M:cljd" "test"))
(defn -main [& args]
  (case (first args)
    "clean" (clean)
    "verify" (verify)
    (println "usage: bb tasks.clj clean|verify")))
