package knygui.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import knygui.model.Book;
import knygui.jdbc.ConnectionHandler;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookLoader {
	private ObservableList<Book> bookData;
	
	public ObservableList<Book> getBooks(){
		return bookData;
	}
	
	public void setBooks(ObservableList<Book> bookData) {
		this.bookData = bookData;
	}
	
	public void loadData() {
		String query = "SELECT * FROM book"
		try {
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			rs.next();
			
		}
	}
}
