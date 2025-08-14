package com.example;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class User {
    private IntegerProperty userId = new SimpleIntegerProperty();
    private StringProperty fName = new SimpleStringProperty();
    private StringProperty lName = new SimpleStringProperty();
    private IntegerProperty points = new SimpleIntegerProperty();
    
    public User(int userId, String fName, String lName, int points) {
        this.userId.set(userId);
        this.fName.set(fName);
        this.lName.set(lName);
        this.points.set(points);
    }

    // Correct getters for property objects (used by PropertyValueFactory)
    public IntegerProperty userIdProperty() {
        return userId;
    }

    public StringProperty fNameProperty() {
        return fName;
    }

    public StringProperty lNameProperty() {
        return lName;
    }

    public IntegerProperty pointsProperty() {
        return points;
    }

    // Standard getters for primitive values
    public int getUserId() {
        return userId.get();
    }
    
    public String getFName() {
        return fName.get();
    }
    
    public String getLName() {
        return lName.get();
    }

    public int getPoints() {
        return points.get();
    }
    
    // Standard setters for primitive values
    public void setUserId(int userId) {
        this.userId.set(userId);
    }
    
    public void setFName(String fName) {
        this.fName.set(fName);
    }
    
    public void setLName(String lName) {
        this.lName.set(lName);
    }
    
    public void setPoints(int points) {
        this.points.set(points);
    }

/*TODO 3: add constructor, getters and setters */
    
    
}
