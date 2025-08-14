package org.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatabaseHandler {

    private final String url = "jdbc:mysql://localhost:3306/clicknbuy";
    private final String user = "root";
    private final String password = "password";

    @SuppressWarnings("exports")
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public String getAllUsers() throws SQLException {
        String userData = "";
        String query = "SELECT * FROM user";
        Connection clicknbuyConnection = getConnection();
        Statement queryStatement = clicknbuyConnection.createStatement();
        ResultSet userResultSet = queryStatement.executeQuery(query);

        while (userResultSet.next()) {
            userData += userResultSet.getInt("user_id") + ", " +
                        userResultSet.getString("username") + ", " +
                        userResultSet.getString("user_email") + ", " +
                        userResultSet.getString("first_name") + ", " +
                        userResultSet.getString("last_name") + ", " +
                        userResultSet.getString("phone_number") + ", " +
                        userResultSet.getInt("reward_points") + "\n";
        }
        return userData;
    }

    public ObservableList<User> getUsersAsObservableList() throws SQLException {

        ObservableList<User> users = FXCollections.observableArrayList();
        String query = "SELECT * FROM user";

        Connection clicknbuyConnection = getConnection();
        Statement queryStatement = clicknbuyConnection.createStatement();
        ResultSet userResultSet = queryStatement.executeQuery(query);

        while (userResultSet.next()) {
            int userId = userResultSet.getInt("user_id");
            String username = userResultSet.getString("username");
            String userEmail = userResultSet.getString("user_email");
            String firstName = userResultSet.getString("first_name");
            String lastName = userResultSet.getString("last_name");
            String phoneNumber = userResultSet.getString("phone_number");
            int rewardPoints = userResultSet.getInt("reward_points");

            User newUser = new User(userId, username, userEmail, firstName, lastName, phoneNumber, rewardPoints);
            users.add(newUser);
        }

        userResultSet.close();
        queryStatement.close();
        clicknbuyConnection.close();

        return users;

    }
}
