package org.example.timelinelab;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application {

    private static Scene scene;

    private String[] trainDetails = { /* intialize 5 unique train names*/
    "Train 101: City Express - Platform 2",
    "Train 207: Midnight Flyer - Platform 5",
    "Train 411: Coastal Runner - Platform 3",
    "Train 808: Summit Express - Platform 1",
    "Train 522: Desert Star - Platform 4" };

    private int currentIndex = 0; // To track which train is currently displayed


    @Override
    public void start(Stage primaryStage) {
        // Clear all the code from the start method
        // A Label will act as the notice board, displaying the next arriving train.
        Label noticeBoard = new Label(trainDetails[currentIndex]);
        // A VBox (Vertical Box) will stack the Label vertically within the window. You’ll want to add some vertical spacing between the components.
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        // Create a Scene using the VBox layout and set it on the primary Stage.
        vbox.getChildren().add(noticeBoard);

        if(scene == null) {
            scene = new Scene(vbox, 640, 480);
        } else {
            scene.setRoot(vbox);
        }

        primaryStage.setScene(scene);
        primaryStage.show();

        /* Use JavaFX’s Timeline or AnimationTimer to create a repeating task. This task will update the Label with the next train’s details every 5 seconds. */

        /* In the repeating task, you’ll update the Label with the next train’s details from the array.
            After displaying the last train, cycle back to the first one.
        */
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.seconds(5), event -> {
                // Update the currentIndex as well as the text of the Label
                currentIndex = (currentIndex + 1) % trainDetails.length;
                noticeBoard.setText(trainDetails[currentIndex]);
            })
        );
        // Set the timeline to run indefinitely
        timeline.setCycleCount(Timeline.INDEFINITE);
        // Start the timeline animation
        timeline.play();

    }

    public static void main(String[] args) {
        /* call the launch method */
        launch();
    }
}
