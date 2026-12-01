package knygui.model;


//class to store user info
public class User {
	private int userID;
	private String username;
	private String password;
	private String role;
	
	public User(String user, String pass, String role) {
		this.username = user;
		this.password = pass;
		this.role = role;
	}
	
	//setter
	public void setUsername(String username) {
		this.username = username;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public void setID(int id) {
		this.userID = id;
	}
	//getter
	public String getRole() {
		return this.role;
	}
}
