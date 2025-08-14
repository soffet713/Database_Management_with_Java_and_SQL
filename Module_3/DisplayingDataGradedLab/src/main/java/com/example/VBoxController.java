package com.example;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class VBoxController {

    @FXML
    private Label cityLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Button nextButton;

    @FXML
    private Button prevButton;

    @FXML
    private Label zipcodeLabel; 

    private List<String[]> personData = FXCollections.observableArrayList();
    int currentIndex = 0;

    /*  define initialize() method that is called automatically.*/
    @FXML
    public void initialize() {
        /* call the fetchPersonData() method first*/
        personData = fetchPersonData();  // Fetch data from the database
        if (!personData.isEmpty()) {
            /* call the displayRecord() to show the 
            contents of person at currentIndex on the application window*/
            displayRecord(currentIndex);
        }
    }

    /*  Define fetchPersonData() method to read all records in person table in an ArrayList */

    private List<String[]> fetchPersonData() {
        List<String[]> data = new ArrayList<>();

        /* Construct a SQL query string SQL Query 
        to select name, city, zipcode from person*/
        String query = "SELECT name, city, zipcode FROM person";

        try (Connection connection = Database.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            // Iterate through the result set and store each record
            while (resultSet.next()) {
                /* store name, city and zipcode in string variables 
                with resultSet.getString() method*/
                String name = resultSet.getString("name");
                String city = resultSet.getString("city");
                String zipcode = resultSet.getString("zipcode");

                data.add(new String[]{name, city, zipcode});
            }

        } catch (Exception e) {
            e.printStackTrace();  // Handle exception (log or show error message)
        }

        return data;
    }

    private void displayRecord(int index) {
        /* fetch information of person at current index 
        from personData arraylist. Set nameLabel to the name field*/
        String[] person = personData.get(index);
        nameLabel.setText("Name: " + person[0]);
        /* similarly set cityLabel and zipcodeLabel*/
        cityLabel.setText("City: " + person[1]);
        zipcodeLabel.setText("Zipcode: " + person[2]);
    }
    

     @FXML
    void nextRecord(ActionEvent event) {
        if (currentIndex < personData.size() - 1) {
            /* Inside this method, increment currentIndex 
            and call displayRecord() method.*/
            currentIndex++;
            displayRecord(currentIndex);
        } else {
            currentIndex = 0;
            displayRecord(currentIndex);
        }
    }

    @FXML
    void prevRecord(ActionEvent event) {
        if (currentIndex > 0) {
            currentIndex--;
            displayRecord(currentIndex);
        } else {
            currentIndex = (personData.size() - 1);
            displayRecord(currentIndex);
        }
    }

    @FXML
    void switchHScene(ActionEvent event) throws IOException{
        /* set the hboxscene.fxml as the root of application window*/
        // Load the FXML file fro the new scene
        Parent root = FXMLLoader.load(getClass().getResource("hboxscene.fxml"));

        // Get the current stage from the event source
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Create a new scene with the loaded FXML content
        Scene scene = new Scene(root);

        // Set the new scene on the stage
        stage.setScene(scene);
        stage.show();
    }
    
}
