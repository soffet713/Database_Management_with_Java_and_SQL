package org.javagui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class PrimaryEventHandler {

    // Hidden constructor to prevent instantiation
    private PrimaryEventHandler() {}

    // Handles the event when the primary button is clicked
    public static EventHandler<ActionEvent> getPrimaryButtonHandler() {
        return event -> {
            try {
                App.setRoot("secondary");
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }

    // Handles the event when the secondary button is clicked
    public static EventHandler<ActionEvent> getSecondaryButtonHandler() {
        return event -> {
            try {
                App.setRoot("primary");
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
}
