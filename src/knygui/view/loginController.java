package knygui.view;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import knygui.model.User;
import knygui.jdbc.ConnectionHandler;
import knygui.MainApp;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class loginController {
	//everytime i have to write these text fields out a tiny part of me dies
	//login page
	@FXML
	private TextField loginUser;
	@FXML
	private TextField loginPass;
	//creation page
	@FXML
	private TextField cUser;
	@FXML
	private TextField cPass;
	@FXML 
	private TextField cName;
	@FXML
	private TextField cSurname;
	@FXML
	private TextField cEmail;
	@FXML
	private TextField cAddress;
	@FXML
	private TextField cAddressTwo;
	@FXML
	private TextField cCity;
	@FXML
	private TextField cCountry;
	@FXML
	private TextField cPost;
	@FXML
	private TextField cNumber;
	//add em to a list for easy iteration
	private ArrayList<TextField> requiredFields = new ArrayList<TextField>();
	//ew
	//oh god im gonna have to do this for EVERYTHING BOMBOCLAAAAAAAAAAT
	//error labels
	@FXML
	private Label cErrorMessage;
	@FXML
	private Label logErrorMessage;
	//tabs
	@FXML
	private TabPane loginPane;
	private MainApp mainApp;
	
	public loginController() {
	}
	
	@FXML
	private void initialize() {
		requiredFields.add(cUser);
		requiredFields.add(cPass);
		requiredFields.add(cName);
		requiredFields.add(cSurname);
		requiredFields.add(cAddress);
		requiredFields.add(cCity);
		requiredFields.add(cCountry);
		requiredFields.add(cPost);
		requiredFields.add(cNumber);
		//if it aint broke dont fix it, i say, as my eyelid twitches for the 256th time
	}
	
	@FXML
	private void handleLogin() {
		if(validateInput()) {
			String query = "SELECT role, UserID FROM user WHERE username = (?) AND password = (?)";
			String username, pass, role = null;
			int id;
			username = loginUser.getText();
			pass = loginPass.getText();
			try {
				Connection con = ConnectionHandler.getConnection();
				PreparedStatement pst = con.prepareStatement(query);
				pst.setString(1, username);
				pst.setString(2, pass);
				ResultSet rs = pst.executeQuery();
				rs.next();
				role = rs.getString("role");
				id = rs.getInt("UserID");
				con.close();
				
				switch (role) {
				case "user":
					ConnectionHandler.changeConnection(role, "passwordUser");
					break;
				case "admin":
					ConnectionHandler.changeConnection(role, "password");
					break;
				case "manager":
					ConnectionHandler.changeConnection(role, "BigBeautifulPassword");
				}
				User.setRole(role);
				User.setID(id);
				setMainApp(mainApp);
				mainApp.showOverview();
				//AUUUUUUUUUUUUUUUUUUUUGH JEI VEIKIA TAI VEIKIA AUGHGHGHGHGHGH
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	
	@FXML
	private void handleCreation() {
		if(validateInput()) {
			//lord have mercy for the sins ive commited here. i just want this to be done with
			String query = "INSERT INTO user VALUES ((?), (?), (?), 'user')";
			String queryID;
			String username, pass;
			int id;
			username = cUser.getText();
			pass = cPass.getText();
			try {
				queryID = "SELECT UserID FROM user ORDER BY UserID DESC LIMIT 1";
				Connection con = ConnectionHandler.getConnection();
				PreparedStatement pst = con.prepareStatement(queryID);
				ResultSet rs = pst.executeQuery();
				rs.next();
				int uid = rs.getInt("UserID");
				uid += 1;
				
				query = "INSERT INTO user VALUES ((?), (?), (?), 'user')";
				pst = con.prepareStatement(query);
				pst.setInt(1, uid);
				pst.setString(2, username);
				pst.setString(3, pass);
				pst.execute();
				
				queryID = "SELECT CountryID FROM country ORDER BY CountryID DESC LIMIT 1";
				pst = con.prepareStatement(queryID);
				rs = pst.executeQuery();
				rs.next();
				int countryID = rs.getInt("CountryID");
				countryID += 1;
				
				query = "INSERT INTO country VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, countryID);
				pst.setString(2, cCountry.getText());
				pst.execute();
				
				queryID = "SELECT CityID FROM city ORDER BY CityID DESC LIMIT 1";
				pst = con.prepareStatement(queryID);
				rs = pst.executeQuery();
				rs.next();
				int cityID = rs.getInt("CityID");
				countryID += 1;
				
				query = "INSERT INTO city VALUES ((?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, countryID);
				pst.setInt(2, cityID);
				pst.setString(3, cCity.getText());
				
				queryID = "SELECT AddressID FROM shipaddress ORDER BY AddressID DESC LIMIT 1";
				pst = con.prepareStatement(queryID);
				rs = pst.executeQuery();
				rs.next();
				int adressID = rs.getInt("AddressID");
				adressID += 1;
				
				query = "INSERT INTO shipaddress VALUES ((?), (?), (?), (?), (?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, adressID);
				pst.setInt(2, countryID);
				pst.setInt(3, cityID);
				pst.setString(4, cAddress.getText());
				pst.setString(5, cAddressTwo.getText());
				pst.setString(6, cPost.getText());
				pst.setString(7, cNumber.getText());
				pst.execute();
				
				queryID = "SELECT CustID FROM customer ORDER BY CustID DESC LIMIT 1";
				pst = con.prepareStatement(queryID);
				rs = pst.executeQuery();
				rs.next();
				int custID = rs.getInt("CustID") + 1;
				
				query = "INSERT INTO customer VALUES ((?), (?), (?), (?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, custID);
				pst.setInt(2, uid);
				pst.setString(3, cName.getText());
				pst.setString(4, cSurname.getText());
				pst.setString(5, cEmail.getText());
				pst.setInt(6, adressID);
				pst.execute();
				
				User.setRole("user");
				User.setID(uid);
				
				con.close();
				setMainApp(mainApp);
				mainApp.showOverview();
				//IT WORKS I DONT CARE ANYMORE IT WORKS IT WORKS IT WORKS IT WORKS
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void setMainApp(MainApp mainApp) {
		this.mainApp = mainApp;
	}
	
	private boolean userExists(String user, String pass) {
		String sqlQuery = "SELECT username, password FROM user WHERE username = (?) AND password = (?)";
		try{
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(sqlQuery);
			pst.setString(1, user);
			pst.setString(2, pass);
			ResultSet rs = pst.executeQuery();
			if(!rs.isBeforeFirst()) {
				return false;
			}
			else {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	private boolean validateInput() {
		String error = "";
		int index;
		index = loginPane.getSelectionModel().getSelectedIndex();
		switch (index) {
		case 0:
			logErrorMessage.setVisible(false);
			if (loginUser.getText().length() == 0 || loginPass.getText().length() == 0) {
				error += "Laukas negali būti tuščias.";
				break;
			}
			else {
				if(!userExists(loginUser.getText(), loginPass.getText())) {
					error += "Tokio naudotojo nėra.";
					break;
				}
			}
			break;
		case 1:
			cErrorMessage.setVisible(false);
			for(TextField rf: requiredFields) {
				if(rf.getText().length() == 0) {
					error += "Pažymėtas laukas negali būti tuščias.";
					break;
				} else {
					if(userExists(cUser.getText(), cPass.getText())) {
						error += "Paskyra jau egzistuoja.";
						break;
					}
				}
			}
			break;
		}
		
		if (error.length() == 0) {
			return true;
		}
		else {
			switch (index) {
			case 0:
				logErrorMessage.setText(error);
				logErrorMessage.setVisible(true);
				break;
			case 1:
				cErrorMessage.setText(error);
				cErrorMessage.setVisible(true);
				break;
			}
			return false;
		}
	}
}

