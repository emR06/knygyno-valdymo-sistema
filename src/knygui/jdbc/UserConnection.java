package knygui.jdbc;

public class UserConnection {
	private final String url;
	private String user;
	private String pass;

	//constructor
	public UserConnection(String user, String pass) {
		this.url = "jdbc:mysql://localhost:3306/bookstore";
		this.user = user;
		this.pass = pass;
	}
	
	//setters for login
	public void setUser(String name) {
		this.user = name;
	}
	public void setPass(String password) {
		this.pass = password;
	}
	//getters
	public String getUser() {
		return this.user;
	}
	public String getPass() {
		return this.pass;
	}
	public String getURL() {
		return this.url;
	}
}
