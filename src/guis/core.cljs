(ns guis.core
  (:require [replicant.dom :as r]))

(defn render-ui []
  (r/render
    js/document.body
    [:div.m.8
     [:h1.text.lg "Counter"]
     [:div.flex.gap-4.items-center
      [:div "Number is 0"]
      [:button.btn "Count!!"]]]))

