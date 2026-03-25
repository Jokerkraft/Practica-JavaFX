package com.example.demofx.controller;

import com.example.demofx.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.io.IOException;

public class WelcomeController {
    @FXML private Label userNameLabel;
    @FXML private Label userInitialsLabel;

    public void setUser(User user) {
        if (user == null) return;
        userNameLabel.setText(user.getFullName());
        String[] parts = user.getFullName().trim().split("\\s+");
        String initials = parts.length >= 2
                ? "" + parts[0].charAt(0) + parts[1].charAt(0)
                : "" + parts[0].charAt(0);
        userInitialsLabel.setText(initials.toUpperCase());
    }

    @FXML
    private void handleLogout(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/demofx/auth-view.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }
}