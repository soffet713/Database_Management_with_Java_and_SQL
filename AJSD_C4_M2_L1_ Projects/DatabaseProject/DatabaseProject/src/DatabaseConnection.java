import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    public static void main(String[] args)
    {
        // Connection details for the Chinook MySQL database
        String url = "jdbc:mysql://localhost:3306/chinook";
        String user = "root";
        String password = "password";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Connected to the Chinook database!");
                // Create statement object
                Statement stmt = conn.createStatement();
                // Execute the query to fetch artist names
                ResultSet rs = stmt.executeQuery("SELECT Name FROM Artist");
                // Iterate through the ResultSet and print each artist's name
                while (rs.next()) {
                    String artistName = rs.getString("Name"); // retrive artist name
                    System.out.println("Artist: " + artistName); // print artist name
                }
                // close the ResultSet and Statement after use
                rs.close();
                stmt.close();
                // close the database connection
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

        try {
            // Establish a connection to the database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database successfully!");

            // Prepare the SQL statement with a parameterized query
            String query = "SELECT Title FROM album WHERE ArtistId = (SELECT ArtistId FROM artist WHERE Name = ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            // Set the artist name parameter in the prepared statement
            pstmt.setString(1, "AC/DC");

            // Execute the query to get album titles
            ResultSet rs = pstmt.executeQuery();

            // Iterate through the ResultSet and print each album title
            while (rs.next()) {
                String albumTitle = rs.getString("Title"); // Retrieve album title
                System.out.println("Album: " + albumTitle); // Print album title
            }

            // Close the ResultSet and PreparedStatement after use
            rs.close();
            pstmt.close();
            // Close the database connection
            conn.close();
        } catch (SQLException e) {
            // Handle any SQL exceptions that occur
            e.printStackTrace();
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Connected to the database successfully!");
                CallableStatement cstmt = conn.prepareCall("{call GetSalesReport()}");
                ResultSet rs = cstmt.executeQuery();

                while (rs.next()) {
                    int invoiceId = rs.getInt("InvoiceId");
                    double total = rs.getDouble("Total");
                    System.out.printf("InvoiceId: %d, Total: $%.2f%n",invoiceId,total);
                }
                // close the ResultSet and CallableStatement
                rs.close();
                cstmt.close();
            }
        } catch (SQLException e) {
            // Handle any SQL exceptions that occur
            e.printStackTrace();
        }

        // Example genre to search for
        String genre = "Rock";

        try {
            // Establish a connection to the database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database successfully!");

       
            String query = "SELECT Name FROM track WHERE GenreId = (SELECT GenreId FROM genre WHERE Name = ?)";
            

            PreparedStatement pstmt = conn.prepareStatement(query);

            // Set the genre parameter in the prepared statement
            pstmt.setString(1, genre);

            // Execute the query to get track names
            ResultSet rs = pstmt.executeQuery();

            // Iterate through the ResultSet and print each track name
            while (rs.next()) {
                String trackName = rs.getString("Name"); // Retrieve track name
                System.out.println("Track: " + trackName); // Print track name
            }

            // Close the ResultSet and PreparedStatement after use
            rs.close();
            pstmt.close();
            // Close the database connection
            conn.close();
        } catch (SQLException e) {
            // Handle any SQL exceptions that occur
            e.printStackTrace();
        }
    }
}
