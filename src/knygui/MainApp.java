package knygui;

import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import knygui.model.Book;
import knygui.view.overviewController;

public class MainApp extends Application {
	private Stage primaryStage;
	private BorderPane rootLayout;
	private ObservableList<Book> bookData = FXCollections.observableArrayList();
	
	//super messy temp solution, here goes
	//future ema: you'll need to grab data from the database and iterate over everything to add entries
	public MainApp() {
		bookData.add(new Book("Niekada nemeluok", "Freida McFadden", "Trileris", LocalDate.of(2026, 1, 1), 3, 24.99f, 4.5f));
		bookData.add(new Book("Aviacinis rokenrolas", "Simonas Bartkus", "Dokumentinis", LocalDate.of(2026, 2, 2), 6, 30.59f, 3.2f));
	}
	
	public ObservableList<Book> getBookData(){
		return bookData;
	}
	
	@Override
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		this.primaryStage.setTitle("Knygyno valdymo sistema");
		initRootLayout();
		showLogin();
		//showOverview();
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
			
			//hand access to controller
			overviewController controller = loader.getController();
			controller.setMainApp(this);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("CLAT");
		}
	}
	public static void main(String[] args) {
		launch(args);
	}
}
