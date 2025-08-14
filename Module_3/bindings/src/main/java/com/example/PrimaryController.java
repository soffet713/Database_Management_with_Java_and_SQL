package com.example;

import java.util.ArrayList;

import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private Label nameLabel;

    @FXML
    private Label passLabel;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField userField;

    @FXML
    private Label userLabel;

    private String checkAvailability(String username) {        
    /* Declare an ArrayList . Add the reserved usernames admin manager and scott*/
        ArrayList<String> usernames = new ArrayList<>();

        if (username.equals("") || username.isEmpty()) {
            return "User name cannot be empty";
        }
        /* The method should return a string "User name cannot be empty" if the an empty string is passed*/
        if (usernames.contains(username)) {
            return "Not Available";
        }
      /* The method should return "Not available" if the chosen name is in the list, otherwise “Available”*/
        return "Available";
    }

    /* define checkAvailibility() method in the PrimaryController class*/
    private String checkPasswordStrength(String password) {
        String passwordStrength;
        int length=password.length();
        /* find the length of password string. The method returns weak if the 
        length is less than 4, medium if it is between 4 to 8, and strong if it is 
        greater than 8*/
        if (length < 4) {
            passwordStrength = "weak";
        } else if (length < 8) {
            passwordStrength = "medium";
        } else {
            passwordStrength = "strong";
        }
        return "Password Strength: "+passwordStrength;
    }

    StringProperty userTextProperty = new SimpleStringProperty("");
    StringProperty pwTextProperty = new SimpleStringProperty("");

    @FXML
    public void initialize() {
        // Bind the TextField's text to the StringProperty
        /* create bidirectional binding between userTextProperty and UserField*/

        userTextProperty.bindBidirectional(userField.textProperty());   
        /* Similarly, create bidirectional binding between pwTextProperty and passwordField*/     
        pwTextProperty.bindBidirectional(passwordField.textProperty());
        /* Use createStringBinding() function to create String binding between userLabel and userField. Pass checkAvailability() as the function argument and userField’s textProperty as the dependency.*/
        userLabel.textProperty().bind(Bindings.createStringBinding(
                    () -> checkAvailability(userField.getText()),
                    userField.textProperty()
                ));

        passLabel.textProperty().bind(Bindings.createStringBinding(
            () -> checkPasswordStrength(passwordField.getText()),
            passwordField.textProperty()
        ));
    }
}
