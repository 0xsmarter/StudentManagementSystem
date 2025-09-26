package com.studentmanagementsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField nameField;
    @FXML private TextField surnameField;
    @FXML private TextField idField;
    @FXML private TextField emailField;
    @FXML private Button loginButton;

    // Hardcoded manager credentials
    private static final String MANAGER_NAME = "Admin";
    private static final String MANAGER_SURNAME = "Smith";
    private static final String MANAGER_ID = "M001";
    private static final String MANAGER_EMAIL = "admin@uni.edu";

    private Runnable onLoginSuccess;

    public void setOnLoginSuccess(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }

    @FXML
    private void handleLogin() {
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String id = idField.getText().trim();
        String email = emailField.getText().trim();

        if (name.isEmpty() || surname.isEmpty() || id.isEmpty() || email.isEmpty()) {
            showAlert("Error", "All fields are required.");
            return;
        }

        if (name.equals(MANAGER_NAME) && surname.equals(MANAGER_SURNAME) &&
                id.equals(MANAGER_ID) && email.equals(MANAGER_EMAIL)) {
            if (onLoginSuccess != null) {
                onLoginSuccess.run();
            }
        } else {
            showAlert("Error", "You are not the manager, try again.");
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}