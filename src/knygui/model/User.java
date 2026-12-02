package knygui.model;


//class to store user info
public class User {
	private static int userID;
	private static String role;
	
	//setter
	public static void setRole(String rol) {
		role = rol;
	}
	public static void setID(int id) {
		userID = id;
	}
	//getter
	public static int getID() {
		return userID;
	}
	public static String getRole() {
		return role;
	}
}
