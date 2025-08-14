package org.practice;

public class User {
    private int userId;
    private String username;
    private String userEmail;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private int rewardPoints;
    
    public User(int userId, String username, String userEmail, String firstName, String lastName, String phoneNumber,
            int rewardPoints) {
        this.userId = userId;
        this.username = username;
        this.userEmail = userEmail;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.rewardPoints = rewardPoints;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId + ", username=" + username + ", userEmail=" + userEmail + ", firstName="
                + firstName + ", lastName=" + lastName + ", phoneNumber=" + phoneNumber + ", rewardPoints="
                + rewardPoints + "]";
    }
}
