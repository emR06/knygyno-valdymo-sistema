package knygui.jdbc;

import java.sql.*;
import knygui.jdbc.UserConnection;

public class ConnectionHandler {
	//errr gonna have to hook this up to a login thing
	private static UserConnection conInfo = new UserConnection("login", "loginPassword");
	
	public static void changeConnection(String user, String pass) {
		conInfo.setUser(user);
		conInfo.setPass(pass);
	}
	
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(conInfo.getURL(),conInfo.getUser(),conInfo.getPass());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
