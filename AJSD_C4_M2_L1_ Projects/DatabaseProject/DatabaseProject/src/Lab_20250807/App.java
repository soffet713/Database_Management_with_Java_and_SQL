package Lab_20250807;

import java.sql.SQLException;

public class App 
{
    public static void main( String[] args )
    {
    
    User newUser = new User("betty.george","betty.george@email.com","Betty","George","+11536549870",15000);
    
    UserDAO userDAO = new UserDAO();
    
    try {
        int rowsUpdate = userDAO.addUser(newUser);
        if (rowsUpdate == 1) {
            System.out.println("New User Added Successfully!");
        } else {
            System.out.println("Cannot add user.");
        }
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    } catch (SQLException e) {
        e.printStackTrace();
    }
           
       
    }
}
