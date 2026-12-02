package knygui.view;

//import time
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import knygui.MainApp;
import knygui.model.Book;
import knygui.util.DateUtil;
import javafx.scene.layout.AnchorPane;
import knygui.model.User;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tab;

public class overviewController {
	@FXML
	private TableView<Book> bookList;
	@FXML
	private TableColumn<Book, String> bookTitle;
	@FXML
	private TabPane tabOverview;
	@FXML
	private Tab clientCart, editBook, clientOrder;
	
	//oh my gad brah i dont remember what i put in the gui
	@FXML
	private Label titleLabel, authorLabel, genreLabel, rdLabel, quantityLabel, priceLabel, ratingLabel, langLabel;
	@FXML
	private AnchorPane bookView;
	
	private MainApp mainApp;
	
	public overviewController() {
	}
	
	@FXML
	private void initialize() {
		bookTitle.setCellValueFactory(cellData -> cellData.getValue().titleProperty());
		
		showDetails(null);
		bookList.getSelectionModel().selectedItemProperty().addListener(
				(observable, oldValue, newValue) -> showDetails(newValue));
		
		switch (User.getRole()) {
		case "user":
			hideTab(editBook);
			hideTab(clientOrder);
			break;
		case "manager":
			hideTab(clientCart);
			hideTab(clientOrder);
			break;
		case "admin":
			hideTab(clientCart);
			break;
		}
		
	}
	
	public void setMainApp(MainApp mainApp) {
		this.mainApp = mainApp;
		//bookList.setItems(mainApp.getBookData());
	}
	
	private void showDetails(Book book) {
		if(book != null) {
			bookView.setVisible(true);
			titleLabel.setText(book.getTitle());
			authorLabel.setText(book.getAuthor());
			genreLabel.setText(book.getGenre());
			rdLabel.setText(DateUtil.format(book.getDate()));
			quantityLabel.setText(Integer.toString(book.getQuantity()));
			priceLabel.setText(Float.toString(book.getPrice()));
			ratingLabel.setText(Float.toString(book.getRating()));
		}
		else {
			bookView.setVisible(false);
		}
	}
	
	private void hideTab(Tab tab) {
		tabOverview.getTabs().remove(tab);
	}
}
