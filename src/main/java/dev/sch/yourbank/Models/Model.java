package dev.sch.yourbank.Models;

import dev.sch.yourbank.Views.ViewFactory;

public class Model {
    private final ViewFactory viewFactory;
    private static Model instance;

    public Model() {
        this.viewFactory = new  ViewFactory();
    }

    public static synchronized Model getInstance() {
        if (instance == null) {
            instance = new Model();
        }

        return instance;
    }

    public ViewFactory getViewFactory() {
        return viewFactory;
    }
}