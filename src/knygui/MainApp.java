package knygui;

import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;

public class MainApp extends Application {

	private Stage primaryStage;
	private BorderPane rootLayout;
	
	@Override
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		this.primaryStage.setTitle("Knygyno valdymo sistema");
		initRootLayout();
		showOverview();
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
	
	public void showOverview() {
		try {
			//load
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(MainApp.class.getResource("view/bookOverview.fxml"));
			AnchorPane bookOverview = (AnchorPane) loader.load();
			//show
			rootLayout.setCenter(bookOverview);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("CLAT");
		}
	}
	public static void main(String[] args) {
		launch(args);
	}
}
