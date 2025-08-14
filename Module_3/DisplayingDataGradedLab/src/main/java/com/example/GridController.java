package com.example;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GridController {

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

    private List<String[]> personData;  // List to store fetched records
    private int currentIndex = 0;

   @FXML
public void initialize() {
    personData = fetchPersonData();  // Fetch data from the database
    if (!personData.isEmpty()) {
        displayRecord(currentIndex);
    }
}


private List<String[]> fetchPersonData() {
    List<String[]> data = new ArrayList<>();

    String query = "SELECT name, city, zipcode FROM person";

    try (Connection connection = Database.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery()) {

        while (resultSet.next()) {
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
        nameLabel.setText(person[0]);
        nameLabel.prefWidth((double) (person[0].length() * 6.5));
        /* Set cityLabel and zipcodeLabel*/
        cityLabel.setText(person[1]);
        cityLabel.prefWidth((double) (person[1].length() * 6.5));
        zipcodeLabel.setText(person[2]);
        zipcodeLabel.autosize();
    }
    

     @FXML
    void nextRecord(ActionEvent event) {
        if (currentIndex < personData.size() - 1) {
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
    void switchVScene(ActionEvent event) throws IOException{
        /* set the vboxscene.fxml as the root of application window*/
        // Load the FXML file fro the new scene
        Parent root = FXMLLoader.load(getClass().getResource("vboxscene.fxml"));

        // Get the current stage from the event source
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Create a new scene with the loaded FXML content
        Scene scene = new Scene(root);

        // Set the new scene on the stage
        stage.setScene(scene);
        stage.show();
    }

}
