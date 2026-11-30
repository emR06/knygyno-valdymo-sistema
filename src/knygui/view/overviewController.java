package knygui.view;

//import time
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import knygui.MainApp;
import knygui.model.Book;
import knygui.util.DateUtil;

public class overviewController {
	@FXML
	private TableView<Book> bookList;
	@FXML
	private TableColumn<Book, String> bookTitle;
	
	//oh my gad brah i dont remember what i put in the gui
	@FXML
	private Label titleLabel;
	@FXML
	private Label authorLabel;
	@FXML
	private Label genreLabel;
	@FXML
	private Label rdLabel;
	@FXML
	private Label quantityLabel;
	@FXML
	private Label priceLabel;
	@FXML
	private Label ratingLabel;
	
	private MainApp mainApp;
	
	public overviewController() {
	}
	
	@FXML
	private void initialize() {
		bookTitle.setCellValueFactory(cellData -> cellData.getValue().titleProperty());
		
		showDetails(null);
		bookList.getSelectionModel().selectedItemProperty().addListener(
				(observable, oldValue, newValue) -> showDetails(newValue));
	}
	
	public void setMainApp(MainApp mainApp) {
		this.mainApp = mainApp;
		bookList.setItems(mainApp.getBookData());
	}
	
	private void showDetails(Book book) {
		if(book != null) {
			titleLabel.setText(book.getTitle());
			authorLabel.setText(book.getAuthor());
			genreLabel.setText(book.getGenre());
			rdLabel.setText(DateUtil.format(book.getDate()));
			quantityLabel.setText(Integer.toString(book.getQuantity()));
			priceLabel.setText(Float.toString(book.getPrice()));
			ratingLabel.setText(Float.toString(book.getRating()));
		}
		else {
			titleLabel.setText("");
			authorLabel.setText("");
			genreLabel.setText("");
			rdLabel.setText("");
			quantityLabel.setText("");
			priceLabel.setText("");
			ratingLabel.setText("");
		}
	}
}
