package org.javafx.scenebuilderwithmysql;

import db.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {
    public static class loginController {

        @FXML
        private TextField usernameTextField;
        @FXML private PasswordField enterPasswordField;
        @FXML private Label messageLabel;
        @FXML private Button loginButton, cancelButton;

        @FXML
        void login(ActionEvent event) {
            String username = usernameTextField.getText();
            String password = enterPasswordField.getText();

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "SELECT * FROM user_account WHERE username=? AND password=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, username);
                stmt.setString(2, password);

                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    messageLabel.setText("You have entered correctly.");
                } else {
                    messageLabel.setText("Invalid Login. Please try again.");
                }

            } catch (Exception e) {
                messageLabel.setText("Error occurred: " + e.getMessage());
            }
        }
    }
}
