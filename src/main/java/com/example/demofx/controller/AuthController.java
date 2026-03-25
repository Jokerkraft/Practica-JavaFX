package com.example.demofx.controller;

import com.example.demofx.model.AuthResult;
import com.example.demofx.model.User;
import com.example.demofx.repository.InMemoryUserRepository;
import com.example.demofx.service.AuthService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;


public class AuthController {

    private final AuthService authService = new AuthService(new InMemoryUserRepository());
    private final ObservableList<User> users = FXCollections.observableArrayList();

    @FXML
    private TextField registerNameField;
    @FXML
    private TextField registerEmailField;
    @FXML
    private TextField registerUsernameField;
    @FXML
    private PasswordField registerPasswordField;
    @FXML
    private ChoiceBox<String> registerRoleChoice;
    @FXML
    private Label registerMessageLabel;
    @FXML
    private TextField loginIdentifierField;
    @FXML
    private PasswordField loginPasswordField;
    @FXML
    private Label loginMessageLabel;
    @FXML
    private Label currentUserLabel;
    @FXML
    private ListView<User> usersListView;

    @FXML
    public void initialize() {
        registerRoleChoice.setItems(FXCollections.observableArrayList("ADMIN", "CLIENT"));
        registerRoleChoice.setValue("CLIENT");

        usersListView.setItems(users);
        usersListView.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(User user, boolean empty) {
                super.updateItem(user, empty);
                setText(empty || user == null ? null : user.getDisplaySummary());
            }
        });

        seedDemoUsers();
        refreshUsers();
        currentUserLabel.setText("Ninguna sesión activa");
    }

    @FXML
    private void handleRegister() {
        AuthResult result = authService.register(
                registerNameField.getText(),
                registerEmailField.getText(),
                registerUsernameField.getText(),
                registerPasswordField.getText(),
                registerRoleChoice.getValue()
        );

        if (result.success()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Registro Exitoso");
            alert.setHeaderText(null);
            alert.setContentText("¡El usuario se ha registrado correctamente!");
            alert.showAndWait();

            clearRegisterForm();
            refreshUsers();
            registerMessageLabel.setStyle("-fx-text-fill: #2ecc71;");
            registerMessageLabel.setText("Registro completado.");
        } else {
            registerMessageLabel.setStyle("-fx-text-fill: #e74c3c;");
            registerMessageLabel.setText(result.message());
        }
    }

    @FXML
    private void handleLogin() {
        AuthResult result = authService.login(
                loginIdentifierField.getText(),
                loginPasswordField.getText()
        );
        loginMessageLabel.setText(result.message());

        if (result.success()) {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/example/demofx/welcome-view.fxml")
                );
                Parent root = loader.load();
                User loggedUser = authService.getCurrentUser();
                WelcomeController welcomeController = loader.getController();
                welcomeController.setUser(loggedUser);

                Stage stage = (Stage) loginIdentifierField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.centerOnScreen();
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
                loginMessageLabel.setText("Error al cargar la pantalla de bienvenida");
            }
        } else {
            currentUserLabel.setText("Ninguna sesión activa");
        }
    }

    @FXML
    private void handleLogout() {
        authService.logout();
        loginMessageLabel.setText("Sesión cerrada");
        currentUserLabel.setText("Ninguna sesión activa");
        loginIdentifierField.clear();
        loginPasswordField.clear();
    }

    private void refreshUsers() {
        users.setAll(authService.getRegisteredUsers());
    }

    private void clearRegisterForm() {
        registerNameField.clear();
        registerEmailField.clear();
        registerUsernameField.clear();
        registerPasswordField.clear();
        registerRoleChoice.setValue("CLIENT");
    }

    private void seedDemoUsers() {
        authService.register("Ana Torres", "ana@demo.local", "ana", "Admin123", "ADMIN");
        authService.register("Luis Pérez", "luis@demo.local", "luis", "Cliente123", "CLIENT");
    }
}
