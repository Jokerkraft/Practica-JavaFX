module com.example.demofx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.demofx to javafx.fxml;
    opens com.example.demofx.controller to javafx.fxml;
    exports com.example.demofx;
    exports com.example.demofx.controller;
    exports com.example.demofx.factory;
    exports com.example.demofx.model;
    exports com.example.demofx.repository;
    exports com.example.demofx.service;
    exports com.example.demofx.strategy;
}
