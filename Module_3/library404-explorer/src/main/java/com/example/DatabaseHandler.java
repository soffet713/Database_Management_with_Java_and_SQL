package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatabaseHandler {
    // TODO1: define the database URL in a private static final String variable
    private static final String url = "jdbc:mysql://localhost:3306/404booksnotfoundlibrary"; // Change this to your database URL
    // TODO2: define the database username in a private static final String variable
    private static final String username = "root"; // Change this to your MySQL username
    // TODO3: define the database password in a private static final String variable
    private static final String password = "password"; // Change this to your MySQL password

    // TODO4: define a public static method named getDatabaseConnection that returns a Connection object
    public static Connection getDatabaseConnection() throws SQLException {
        // TODO5: use the DriverManager.getConnection method to establish a connection to the database
        // a. pass the url, username, and password variables as arguments to the getConnection method
        // b. add the return keyword to return the Connection object
        return DriverManager.getConnection(url, username, password);
        // TODO6: add throws SQLException to the method signature to forward the exception to the calling method
    }

    // Method to get the book objects
    public static ObservableList<Book> fetchBooks() throws SQLException {
        
        ObservableList<Book> books = FXCollections.observableArrayList();
        String query = "SELECT * FROM book";

        Connection libraryConnection = getDatabaseConnection();
        Statement queryStatement = libraryConnection.createStatement();
        ResultSet booksResultSet = queryStatement.executeQuery(query);

        while (booksResultSet.next()) {
            int bookId = booksResultSet.getInt("id");
            String title = booksResultSet.getString("title");
            String author = booksResultSet.getString("author");
            int publicationYear = booksResultSet.getInt("publication_year");
            String genre = booksResultSet.getString("genre");

            Book newBook = new Book(bookId, title, author, publicationYear, genre);
            books.add(newBook);
        }

        booksResultSet.close();
        queryStatement.close();
        libraryConnection.close();

        return books;
    }
}
