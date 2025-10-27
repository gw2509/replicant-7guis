(ns guis.dev
  (:require [guis.core :as guis]))

(defn main []
  (guis/render-ui)
  (println "Loaded!"))

(defn ^:dev/after-load reload []
  (guis/render-ui)
  (println "Reloaded!"))