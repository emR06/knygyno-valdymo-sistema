package knygui.jdbc;

import java.sql.*;

public class ConnectionHandler {
	private static String user = "admin";
	private static String pass = "password";
	
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/bookstore",user,pass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void changeConnection(String username, String password) {
    	user = username;
    	pass = password;
    }
}
