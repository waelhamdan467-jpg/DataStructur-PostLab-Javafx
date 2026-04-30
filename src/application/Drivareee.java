package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;

public class Drivareee extends Application {

	@Override
	public void start(Stage primaryStage) {

		BorderPane root1 = new BorderPane();
		TabPane tabgeneral = new TabPane();

		// Display Lab 1 ( Tab 1 )
		Lab1Recursive displaytab1 = new Lab1Recursive();
		// Display Lab 2 ( Tab 2 )
		Lab2Linkedlist displaytab2 = new Lab2Linkedlist();
		// Display Lab 3 ( Tab 3 )
		Lab3DlinkedList displaylab3 = new Lab3DlinkedList();
		// Display Lab 4 ( Tab 4 )
		Lab4cursorArray displaylab4 = new Lab4cursorArray();
		// Display Lab 5 ( Tab 5 )
		Lab5Stack diplaylab5 = new Lab5Stack();
		// Display Lab 5 ( Tab 6 )
		Lab6Queue displaylab6 = new Lab6Queue();
		// Display Lab 5 ( Tab 7 )
		Lab7BST dispplaylab7 = new Lab7BST();

		Tab tlab8 = new Tab("Lab 8");
		Tab tlab9 = new Tab("Lab 9");
		Tab tlab10 = new Tab("Lab 10");
		Tab tlab11 = new Tab("Lab 11");
		Tab tlab12 = new Tab("Lab 12");

		tabgeneral.getTabs().addAll(displaytab1, displaytab2, displaylab3, displaylab4, diplaylab5, displaylab6,
				dispplaylab7, tlab8, tlab9, tlab10, tlab11, tlab12);

		root1.setTop(tabgeneral);

		Scene scene = new Scene(root1, 800, 700);
		primaryStage.setTitle("Activity Lab Data Structur ");
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}
}
