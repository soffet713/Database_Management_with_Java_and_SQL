package org.javagui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        // Load the primary view initially
        loadPrimaryView();

        // Set the scene on the stage and show it
        stage.setScene(scene);
        stage.setTitle("Primary View");
        stage.show();
    }

    static void setRoot(String view) throws IOException {
        if (view.equals("secondary")) {
            loadSecondaryView();
        } else {
            loadPrimaryView();
        }
    }

    // Load the primary view
    private static void loadPrimaryView() throws IOException {
        // Create a label for the primary view
        Label primaryLabel = new Label("This is the Primary View");

        // Create a button for switching to the secondary view
        Button primaryButton = new Button("Switch to Secondary View");

        // Set the event handler for the primary button
        primaryButton.setOnAction(PrimaryEventHandler.getPrimaryButtonHandler());

        // Create a layout (VBox) and add the label and button
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(primaryLabel, primaryButton);
        // If the scene is null (first run), initialize it with the primary view
        if (scene == null) {
            scene = new Scene(vbox, 640, 480);
        } else {
            scene.setRoot(vbox);
        }
    }

    // Load the secondary view
    private static void loadSecondaryView() throws IOException {
        // Create a label for the secondary view
        Label secondaryLabel = new Label("This is the Secondary View");
        // Create a button for switching back to the primary view
        Button secondaryButton = new Button("Switch to Primary View");
        // Set the event handler for the secondary button
        secondaryButton.setOnAction(PrimaryEventHandler.getSecondaryButtonHandler());
        // Create a layout (VBox) and add the label and button
        VBox vbox = new VBox(20);
        vbox.getChildren().addAll(secondaryLabel, secondaryButton);

        // Set the VBox as the root of the scene
        scene.setRoot(vbox);
    }

    public static void main(String[] args) {
        launch();
    }

}