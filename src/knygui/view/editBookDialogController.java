package knygui.view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import knygui.jdbc.ConnectionHandler;
import knygui.model.Book;
import knygui.util.DateUtil;
import java.time.LocalDate;

public class editBookDialogController {
	@FXML
	private TextField editTitle, editAuthor, editGenre, editRD, editLang, editRate, editPrice, editQ;
	@FXML
	private Label errorLabel;
	
	private Stage dialogStage;
	private Book book;
	private boolean okClicked = false;
	private ArrayList<TextField> requiredFields = new ArrayList<TextField>();
	
	@FXML
    private void initialize() {
		requiredFields.add(editTitle);
		requiredFields.add(editAuthor);
		requiredFields.add(editGenre);
		requiredFields.add(editRD);
		requiredFields.add(editLang);
		requiredFields.add(editRate);
		requiredFields.add(editPrice);
		requiredFields.add(editQ);
    }
	
	@FXML
	private void handleOkClicked() {
		if(validateInput()) {
			//just dropped to my knees. another banger incoming fire emoji
			try {
				//getting relevant ids
				String query = "SELECT BookID FROM book ORDER BY BookID DESC LIMIT 1";
				Connection con = ConnectionHandler.getConnection();
				PreparedStatement pst = con.prepareStatement(query);
				ResultSet rs = pst.executeQuery();
				rs.next();
				int bookID = rs.getInt("BookID") + 1;
				
				query = "SELECT AuthorID from author ORDER BY AuthorID DESC LIMIT 1";
				pst = con.prepareStatement(query);
				rs = pst.executeQuery();
				rs.next();
				int authorID = rs.getInt("AuthorID") + 1;
				
				query = "SELECT GenreID FROM genre ORDER BY GenreID DESC LIMIT 1";
				pst = con.prepareStatement(query);
				rs = pst.executeQuery();
				rs.next();
				int genreID = rs.getInt("GenreID") + 1;
				
				query = "SELECT langID from language ORDER BY langID DESC LIMIT 1";
				pst = con.prepareStatement(query);
				rs = pst.executeQuery();
				rs.next();
				int langID = rs.getInt("langID") + 1;
				
				query = "SELECT CoverID FROM cover ORDER BY CoverID DESC LIMIT 1";
				pst = con.prepareStatement(query);
				rs = pst.executeQuery();
				rs.next();
				int coverID = rs.getInt("CoverID") + 1;
				
				//now we gonna insert
				String[] split = editAuthor.getText().split("\\s+");
				String aName = split[0];
				String aSurname = split[1];
				
				query = "INSERT INTO author VALUES ((?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, authorID);
				pst.setString(2, aName);
				pst.setString(3, aSurname);
				pst.execute();
				
				query = "INSERT INTO bookAuthor VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, bookID);
				pst.setInt(2, authorID);
				pst.execute();
				
				query = "INSERT INTO genre VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, genreID);
				pst.setString(2, editGenre.getText());
				pst.execute();
				
				query = "INSERT INTO bookGenre VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, genreID);
				pst.setInt(2, bookID);
				pst.execute();
				
				query = "INSERT INTO language VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, langID);
				pst.setString(2, editLang.getText());
				pst.execute();
				
				query = "INSERT INTO cover VALUES ((?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, coverID);
				pst.setString(2, "../resources/null.png");
				pst.execute();
				
				LocalDate rdDate = DateUtil.parse(editRD.getText());
				java.sql.Date sqlDate = java.sql.Date.valueOf(rdDate);
				query = "INSERT INTO book VALUES ((?), (?), (?), (?), (?), (?), (?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, bookID);
				pst.setInt(2, coverID);
				pst.setString(3, editTitle.getText());
				pst.setDate(4,sqlDate);
				pst.setInt(5, langID);
				pst.setString(6, "lorem ipsum");
				pst.setFloat(7, Float.parseFloat(editPrice.getText()));
				pst.setInt(8, Integer.parseInt(editQ.getText()));
				pst.setFloat(9, Float.parseFloat(editRate.getText()));
				pst.execute();
				//jesus christ
				//now do the same for the other thing
				book.setTitle(editTitle.getText());
				book.setAuthor(editAuthor.getText());
				book.setDate(rdDate);
				book.setGenre(editGenre.getText());
				book.setPrice(Float.parseFloat(editPrice.getText()));
				book.setQuantity(Integer.parseInt(editQ.getText()));
				book.setRating(Float.parseFloat(editRate.getText()));
				book.setLang(editLang.getText());
				book.setID(bookID);
				okClicked = true;
				dialogStage.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	@FXML
	private void handleCancel(){
		dialogStage.close();
	}
	
	public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }
	
	public void setBook(Book book) {
        this.book = book;
        editTitle.setText(book.getTitle());
        editAuthor.setText(book.getAuthor());
        editGenre.setText(book.getGenre());
        editRD.setText(DateUtil.format(book.getDate()));
        editLang.setText(book.getLang());
        editRate.setText(Float.toString(book.getRating()));
        editPrice.setText(Float.toString(book.getPrice()));
        editQ.setText(Integer.toString(book.getQuantity()));
    }
	
	public boolean isOkClicked() {
        return okClicked;
    }
	
	private boolean validateInput() {
		String error = "";
		errorLabel.setVisible(false);
		for(TextField rf: requiredFields) {
			if (rf.getText() == null) {
				error += "Laukas negali būti tuščias.";
				break;
			}
		}
		
		if(error.length() == 0) {
			return true;
		}
		else {
			errorLabel.setText(error);
			errorLabel.setVisible(true);
			return false;
		}
	}
}
