package knygui.view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
//import time
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import knygui.MainApp;
import knygui.jdbc.ConnectionHandler;
import knygui.model.Book;
import knygui.model.CartItem;
import knygui.model.Order;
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
	private TableView<CartItem> cartList;
	@FXML
	private TableColumn<CartItem, String> cartBookName;
	@FXML
	private TableColumn<CartItem, Integer> cartQuantity;
	@FXML
	private TableColumn<CartItem, Float> cartPrice;
	@FXML
	private TableView<Order> orderList;
	@FXML
	private TableColumn<Order, Integer> orderNum;
	@FXML
	private TableColumn<Order, String> clientName, clientSurname;
	@FXML
	private TabPane tabOverview;
	@FXML
	private Tab clientCart, clientOrder;
	
	//oh my gad brah i dont remember what i put in the gui
	@FXML
	private Label titleLabel, authorLabel, genreLabel, rdLabel, quantityLabel, priceLabel, ratingLabel, langLabel;
	@FXML
	private Label orderSum;
	@FXML
	private Label orderNumLabel, orderNameLabel, orderSurnameLabel, orderNumberLabel;
	@FXML
	private AnchorPane bookView, orderView;
	@FXML
	private Button addCart, newBook, removeBook, editBook;
	
	private MainApp mainApp;
	
	
	public overviewController() {
	}
	
	@FXML
	private void initialize() {
		bookTitle.setCellValueFactory(cellData -> cellData.getValue().titleProperty());
		bookList.getSelectionModel().selectedItemProperty().addListener(
				(observable, oldValue, newValue) -> showDetails(newValue));
		
		switch (User.getRole()) {
		case "user":
			hideTab(clientOrder);
			newBook.setVisible(false);
			editBook.setVisible(false);
			removeBook.setVisible(false);
			break;
		case "manager":
			hideTab(clientCart);
			hideTab(clientOrder);
			addCart.setVisible(false);
			
			break;
		case "admin":
			hideTab(clientCart);
			addCart.setVisible(false);
			break;
		}
		
	}
	
	public void setMainApp(MainApp mainApp) {
		this.mainApp = mainApp;
		bookList.setItems(mainApp.getBooks());
		System.out.println(User.getRole());
		if(User.getRole().equals("admin")) {
			mainApp.loadOrderData();
			orderList.setItems(mainApp.getOrder());
			
			orderNum.setCellValueFactory(cellData -> cellData.getValue().getRIDprop().asObject());
			clientName.setCellValueFactory(cellData -> cellData.getValue().getClientNameProp());
			clientSurname.setCellValueFactory(cellData -> cellData.getValue().getClientSurnameProp());
			orderList.getSelectionModel().selectedItemProperty().addListener(
					(observable, oldValue, newValue) -> showOrderDetails(newValue));
		}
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
	
	private void showOrderDetails(Order order) {
		if(order != null) {
			orderView.setVisible(true);
			orderNumLabel.setText(Integer.toString(order.getReceiptID()));
			orderNameLabel.setText(order.getClientName());
			orderSurnameLabel.setText(order.getClientSurname());
			orderNumberLabel.setText(Integer.toString(order.getNumber()));
			//thats for the simple label stuff...
		}
		else {
			orderView.setVisible(false);
		}
	}
	
	private void hideTab(Tab tab) {
		tabOverview.getTabs().remove(tab);
	}
	
	@FXML
	private void handleDeleteBook() {
		int selectedIndex = bookList.getSelectionModel().getSelectedIndex();
		int bookID = bookList.getSelectionModel().getSelectedItem().getBookID();
		//for some unholy reason, the above statement returns a float...despite bookID being int......
		//^^ BECAUSE YOUR GETBOOKID METHOD WAS OF A FLOAT TYPE!!!!!!! DUMBASS
		bookList.getItems().remove(selectedIndex);
		
		try {
			String query = "DELETE FROM book WHERE BookID = (?)";
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, bookID);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@FXML
	private void handleEditBook() {
		Book selectedBook = bookList.getSelectionModel().getSelectedItem();
		boolean okClicked = mainApp.showEditBookDialog(selectedBook);
		if (okClicked) {
			showDetails(selectedBook);
		}
	}
	
	@FXML
	private void handleNewBook() {
		Book tempBook = new Book();
		boolean okClicked = mainApp.showEditBookDialog(tempBook);
		if (okClicked) {
			mainApp.getBooks().add(tempBook);
		}
	}
	
	@FXML
	private void handleAddCart() {
		Book selectedBook = bookList.getSelectionModel().getSelectedItem();
		CartItem tempItem = new CartItem();
		float sum = Float.parseFloat(orderSum.getText());
		tempItem.setBookID(selectedBook.getBookID());
		tempItem.setTitle(selectedBook.getTitle());
		tempItem.setPrice(selectedBook.getPrice());
		sum+=tempItem.getPrice();
		
		mainApp.getCartItems().add(tempItem);
		cartBookName.setCellValueFactory(cellData -> cellData.getValue().cartTitleProperty());
		cartQuantity.setCellValueFactory(cellData -> cellData.getValue().quantityProperty().asObject());
		cartPrice.setCellValueFactory(cellData -> cellData.getValue().priceProperty().asObject());
		
		cartList.setItems(mainApp.getCartItems());
		orderSum.setText(Float.toString(sum));
	}
	
	@FXML
	private void handleOrder() {
		try {
			int receiptID;
			int itemID;
			int custID;
			float sum = Float.parseFloat(orderSum.getText());
			LocalDateTime timestamp = LocalDateTime.now();
			java.sql.Timestamp sqlTime = java.sql.Timestamp.valueOf(timestamp);
			//get ids
			String query = "SELECT ReceiptID FROM receipt ORDER BY ReceiptID DESC LIMIT 1";
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			rs.next();
			receiptID = rs.getInt("ReceiptID") + 1;
			
			query = "SELECT ItemID FROM receiptItem ORDER BY ItemID DESC LIMIT 1";
			pst = con.prepareStatement(query);
			rs = pst.executeQuery();
			rs.next();
			itemID = rs.getInt("ItemID") + 1;
			
			query = "SELECT c.CustID FROM customer c, user u WHERE u.UserID = (?) AND u.UserID = c.UserID";
			pst = con.prepareStatement(query);
			pst.setInt(1, User.getID());
			rs = pst.executeQuery();
			rs.next();
			custID = rs.getInt("CustID");
			
			//insert receipt items
			for(CartItem item: mainApp.getCartItems()){
				query = "INSERT INTO receiptItem VALUES ((?), (?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, itemID);
				pst.setInt(2, item.getBookID());
				pst.setInt(3, 1);
				pst.setFloat(4, item.getPrice());
				pst.executeUpdate();
				
				query = "INSERT INTO receipt VALUES ((?), (?), (?), (?), (?), (?))";
				pst = con.prepareStatement(query);
				pst.setInt(1, receiptID);
				pst.setInt(2, custID);
				pst.setInt(3, itemID);
				pst.setFloat(4, sum);
				pst.setTimestamp(5,sqlTime);
				pst.setTimestamp(6, sqlTime);
				pst.executeUpdate();
				itemID+=1;
			}
			//clear from list
			mainApp.getCartItems().clear();
			orderSum.setText("0");
			//UNC STILL GOT IT !!!!!!!
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
}
