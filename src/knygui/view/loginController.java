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
	private User user;
	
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
			String user, pass, role = null;
			user = cUser.getText();
			pass = cPass.getText();
			try {
				Connection con = ConnectionHandler.getConnection();
				PreparedStatement pst = con.prepareStatement(query);
				pst.setString(1, user);
				pst.setString(2, pass);
				ResultSet rs = pst.executeQuery();
				role = rs.getString("role");
			} catch (SQLException e) {
				e.printStackTrace();
			}
			ConnectionHandler.changeConnection(role,"123"); //123 is a placeholder for now
		}
	}
	
	@FXML
	private void handleCreation() {
		if(validateInput()) {
			user.setUsername(cUser.getText());
			user.setPassword(cPass.getText());
			
		}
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

