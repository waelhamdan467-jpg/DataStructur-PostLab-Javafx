package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Lab3DlinkedList extends Tab {

	private TextArea arealab3;
	private DLinkedList<String> dlinkedlist;

	public Lab3DlinkedList() {
		super("Lab 3");

		dlinkedlist = new DLinkedList<>();

		arealab3 = new TextArea();
		arealab3.setPrefSize(600, 350);
		arealab3.setWrapText(true);
		arealab3.setEditable(false);
		arealab3.setPadding(new Insets(8));
		arealab3.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab3);
		textarea.setPadding(new Insets(0, 30, 90, 30));
		BorderPane popo1 = new BorderPane();

		Label linsert = new Label("Insert:");
		linsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		linsert.setPrefWidth(50);
		TextField tinsert = new TextField();
		Button buttoninsert = new Button("Click");
		buttoninsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hinsert = new HBox(20, linsert, tinsert, buttoninsert);

		Label lsearch = new Label("Search:");
		lsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		lsearch.setPrefWidth(50);
		TextField tsearch = new TextField();
		Button buttonsearch = new Button("Click");
		buttonsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hsearch = new HBox(20, lsearch, tsearch, buttonsearch);

		Label ldelet = new Label("Delet:");
		ldelet.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		ldelet.setPrefWidth(50);
		TextField tdelet = new TextField();
		Button buttondelet = new Button("Click");
		buttondelet.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hdelet = new HBox(20, ldelet, tdelet, buttondelet);

		Button buttontravers = new Button("    Traverse   ");
		buttontravers.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttontraversback = new Button("Traverse Back"); // ريكيرجين
		buttontraversback.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonsize = new Button("      Size        ");
		buttonsize.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonRemoveDuplicate = new Button("Remove Duplicate");
		buttonRemoveDuplicate.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttondeleteall = new Button("Delete All");
		buttondeleteall.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		VBox vbutton = new VBox(10);
		vbutton.getChildren().addAll(buttontravers, buttontraversback, buttonsize, buttonRemoveDuplicate);
		vbutton.setPadding(new Insets(30));

		VBox vlab2 = new VBox(10);
		vlab2.getChildren().addAll(hinsert, hsearch, hdelet, buttondeleteall);
		vlab2.setPadding(new Insets(30));

		HBox hfinaly = new HBox(30);
		hfinaly.getChildren().addAll(vlab2, vbutton);
		hfinaly.setPadding(new Insets(5));

		Label title = new Label("\t\t\t\t\t\t\t\t\tDouble Linked List");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

		popo1.setTop(title);
		popo1.setCenter(hfinaly);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#FFB3B3");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));

		setContent(popo1);

		// 1- Action to insert
		buttoninsert.setOnAction(e -> {
			String insert = tinsert.getText().trim();
			if (insert.isEmpty()) {
				arealab3.setText("Enter a value");
			} else {
				arealab3.clear();
				dlinkedlist.insert(insert);
				arealab3.appendText("Insert : \n " + insert);
				tinsert.clear();
			}
		});

		// 2- Action to search
		buttonsearch.setOnAction(e -> {
			String search = tsearch.getText().trim();
			arealab3.clear();
			boolean res = dlinkedlist.search(search);

			if (res) {
				arealab3.appendText("The item ( " + search + " ) is found");
				tsearch.clear();
			} else {
				arealab3.appendText("The item ( " + search + " ) is not found");
				tsearch.clear();
			}

		});

		// 3- Action to Delete
		buttondelet.setOnAction(e -> {
			String delet = tdelet.getText().trim();
			arealab3.clear();
			boolean res = dlinkedlist.delete(delet);
			if (res) {
				arealab3.appendText("The item ( " + delet + " ) is Deleted");
				tdelet.clear();
			} else {
				arealab3.appendText("The item ( " + delet + " ) is not found");
				tdelet.clear();
			}
		});

		// 4- Action to Traverse
		buttontravers.setOnAction(e -> {
			arealab3.clear();
			arealab3.appendText(dlinkedlist.Traverse());
		});

		// 5- Action to Traverse back
		buttontraversback.setOnAction(e -> {
			arealab3.clear();
			arealab3.appendText(dlinkedlist.Traverseback());
		});

		// 6- Action to display an size
		buttonsize.setOnAction(e -> {
			arealab3.clear();
			arealab3.appendText("The Size of Linked List is : ( " + dlinkedlist.length() + " )");
		});

		// 7- Action to Remove Duplicate
		buttonRemoveDuplicate.setOnAction(e -> {
			arealab3.clear();
			if ((boolean) dlinkedlist.RemoveDuplicate()) {
				arealab3.appendText("Duplicates have been removed successfully !!!!");
			} else {
				arealab3.appendText("The linked list does not contain any items.");
			}
		});

		// 8- Action to delete all item in the linked list
		buttondeleteall.setOnAction(e -> {
			arealab3.clear();
			dlinkedlist.deletall();
			arealab3.appendText("All items have been deleted");
		});

	}
}
