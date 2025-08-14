package org.practice;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        TextArea userTextArea = new TextArea();
        userTextArea.setEditable(false);
        userTextArea.setMinWidth(640);
        userTextArea.setMinHeight(400);

        TableView<User> userTableView = new TableView<>();
        userTableView.setMinWidth(640);
        userTableView.setMinHeight(400);

        TableColumn<User, Integer> userIdColumn = new TableColumn<>("User Id");
        TableColumn<User, String> usernameColumn = new TableColumn<>("Username");
        TableColumn<User, String> userEmailColumn = new TableColumn<>("User Email");
        TableColumn<User, String> firstNameColumn = new TableColumn<>("First Name");
        TableColumn<User, String> lastNameColumn = new TableColumn<>("Last Name");
        TableColumn<User, String> phoneNumberColumn = new TableColumn<>("Phone Number");
        TableColumn<User, Integer> rewardPointsColumn = new TableColumn<>("Reward Points");

        userIdColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        userEmailColumn.setCellValueFactory(new PropertyValueFactory<>("userEmail"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        rewardPointsColumn.setCellValueFactory(new PropertyValueFactory<>("rewardPoints"));

        userTableView.getColumns().add(userIdColumn);
        userTableView.getColumns().add(usernameColumn);
        userTableView.getColumns().add(userEmailColumn);
        userTableView.getColumns().add(firstNameColumn);
        userTableView.getColumns().add(lastNameColumn);
        userTableView.getColumns().add(phoneNumberColumn);
        userTableView.getColumns().add(rewardPointsColumn);

        DatabaseHandler dbHandler = new DatabaseHandler();
        String userData = "";

        ObservableList<User> userList = null;

        try {
            userData = dbHandler.getAllUsers();
            userList = dbHandler.getUsersAsObservableList();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (!userData.isEmpty()) {
            userTextArea.setText(userData);
            userTableView.setItems(userList);
        }

        VBox verticalBox = new VBox(userTextArea, userTableView);
        scene = new Scene(verticalBox, 640, 480);
        stage.setTitle("User Data Viewer");
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}