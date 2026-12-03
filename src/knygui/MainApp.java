package knygui;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import knygui.model.User;
import knygui.view.overviewController;
import knygui.view.editBookDialogController;
import knygui.view.loginController;
import knygui.jdbc.ConnectionHandler;
import knygui.model.Book;
import knygui.model.CartItem;
import knygui.model.Order;

public class MainApp extends Application {
	private Stage primaryStage;
	private BorderPane rootLayout;
	private User user;
	
	private ObservableList<Book> bookData = FXCollections.observableArrayList();
	private ObservableList<CartItem> itemData = FXCollections.observableArrayList();
	private ObservableList<Order> orderData = FXCollections.observableArrayList();
	
	public ObservableList<Book> getBooks(){
		return bookData;
	}
	public void setBooks(ObservableList<Book> bookData) {
		this.bookData = bookData;
	}
	
	public ObservableList<CartItem> getCartItems(){
		return itemData;
	}
	public void setCartItem(ObservableList<CartItem> cartData) {
		this.itemData = cartData;
	}
	
	public ObservableList<Order> getOrder(){
		return orderData;
	}
	public void setOrders(ObservableList<Order> order) {
		this.orderData = order;
	}
	
	@Override
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		this.primaryStage.setTitle("Knygyno valdymo sistema");
		initRootLayout();
		showLogin();
	}

	public void initRootLayout() {
		try {
			//load layout
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(MainApp.class.getResource("view/rootLayout.fxml"));
			rootLayout = (BorderPane) loader.load();
			//show layout
			Scene scene = new Scene(rootLayout);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("BOMBO");
		}
	}
	
	public void showLogin() {
		try {
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(MainApp.class.getResource("view/loginPage.fxml"));
			AnchorPane loginPage = (AnchorPane) loader.load();
			rootLayout.setCenter(loginPage);
			
			loginController controller = loader.getController();
			controller.setMainApp(this);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void showOverview() {
		try {
			//load
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(MainApp.class.getResource("view/bookOverview.fxml"));
			AnchorPane bookOverview = (AnchorPane) loader.load();
			//show
			rootLayout.setCenter(bookOverview);
			//hand access to mainapp for controller
			loadData();
			overviewController controller = loader.getController();
			controller.setMainApp(this);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("CLAT");
		}
	}
	
	public void loadData() {
		String query = "SELECT * FROM book";
		String title;
		LocalDate releaseDate;
		float price;
		float rating;
		int quantity;
		int bookID;
		try {
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				bookID = rs.getInt("BookID");
				title = rs.getString("title");
				price = rs.getFloat("price");
				rating = rs.getFloat("rating");
				quantity = rs.getInt("stock_quantity");
				releaseDate = rs.getObject("release", LocalDate.class);
				bookData.add(new Book(bookID, title,"","","","",releaseDate,quantity,price,rating));
				//four holes, gonna patch em up later
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void loadOrderData() {
		String query = "select distinct c.*, a.*, r.ReceiptID "+
					   " from receipt r, customer c, shipaddress a "+
					   " where r.CustID = c.CustID AND c.AddressID = a.AddressID";
		String name, surname;
		int rid, cid, phone;
		try {
			Connection con = ConnectionHandler.getConnection();
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				name = rs.getString("name");
				surname = rs.getString("surname");
				phone = rs.getInt("phone");
				rid = rs.getInt("ReceiptID");
				cid = rs.getInt("CustID");
				orderData.add(new Order(name, surname, phone, rid, cid));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public boolean showEditBookDialog(Book book) {
		try {
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(MainApp.class.getResource("view/bookEditDialog.fxml"));
        	AnchorPane page = (AnchorPane) loader.load();
        	
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Koreguoti knygą");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(primaryStage);
            Scene scene = new Scene(page);
            dialogStage.setScene(scene);
            editBookDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setBook(book);
            dialogStage.showAndWait();
            
            return controller.isOkClicked();
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	
	public static void main(String[] args) {
		launch(args);
	}
}
