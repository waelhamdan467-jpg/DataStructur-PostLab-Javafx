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

public class Lab2Linkedlist extends Tab {
	private TextArea arealab2;
	private LinkedList<String> linkedlist;

	public Lab2Linkedlist() {
		super("Lab 2");

		linkedlist = new LinkedList<>();

		arealab2 = new TextArea();
		arealab2.setPrefSize(600, 300);
		arealab2.setWrapText(true);
		arealab2.setEditable(false);
		arealab2.setPadding(new Insets(8));
		arealab2.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab2);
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
		HBox htravers = new HBox(20, buttontravers);

		Button buttontraversback = new Button("Traverse Back");
		buttontraversback.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox htraversback = new HBox(20, buttontraversback);

		Button buttonsize = new Button("      Size        ");
		buttonsize.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hsize = new HBox(20, buttonsize);

		Button buttondeletall = new Button("Delete All Item");
		buttondeletall.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hdeleteall = new HBox(20, buttondeletall);

		VBox vbutton = new VBox(10);
		vbutton.getChildren().addAll(htravers, htraversback, hsize, hdeleteall);

		VBox vlab2 = new VBox(10);
		vlab2.getChildren().addAll(hinsert, hsearch, hdelet, vbutton);
		vlab2.setPadding(new Insets(30));

		Label title = new Label("\t\t\t\t\t\t\t\t\t   Single Linked List");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

		popo1.setTop(title);
		popo1.setCenter(vlab2);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#C6FEEF");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));

		setContent(popo1);

		// Action insert
		buttoninsert.setOnAction(e -> {

			String insert = tinsert.getText().trim();
			if (insert.isEmpty()) {
				arealab2.setText("Enter a value");
			} else {
				arealab2.clear();
				linkedlist.insert(insert);
				arealab2.appendText("Insert : \n " + insert);
				tinsert.clear();
			}

		});

		// more Action insert
		buttoninsert.setOnKeyPressed(e -> {
			String insert = tinsert.getText().trim();
			if (insert.isEmpty()) {
				arealab2.setText("Enter a value");
			} else {
				arealab2.clear();
				linkedlist.insert(insert);
				arealab2.appendText("Insert : \n " + insert);
				tinsert.clear();
			}
		});
		// Action Search
		buttonsearch.setOnAction(e -> {
			String search = tsearch.getText().trim();
			arealab2.clear();
			boolean res = linkedlist.Search(search);

			if (res) {
				arealab2.appendText("The item ( " + search + " ) is found");
				tsearch.clear();
			} else {
				arealab2.appendText("The item ( " + search + " ) is not found");
				tsearch.clear();
			}

		});

		// Action Traverse
		buttontravers.setOnAction(e -> {
			arealab2.clear();
			arealab2.appendText(linkedlist.traversl());

		});

		// Action Delete
		buttondelet.setOnAction(e -> {
			String delet = tdelet.getText().trim();
			arealab2.clear();
			boolean res = linkedlist.Delete(delet);

			if (res) {
				arealab2.appendText("The item ( " + delet + " ) is Deleted");
				tdelet.clear();
			} else {
				arealab2.appendText("The item ( " + delet + " ) is not found");
				tdelet.clear();
			}

		});

		// Action Size
		buttonsize.setOnAction(e -> {
			arealab2.clear();
			arealab2.appendText("The Size of Linked List is: " + linkedlist.Size());

		});

		// Action Delete All
		buttondeletall.setOnAction(e -> {
			arealab2.clear();
			linkedlist.Deleteall();
			arealab2.appendText("All items have been deleted");

		});

		// Action Traverse Back
		buttontraversback.setOnAction(e -> {
			arealab2.clear();
			arealab2.appendText(linkedlist.reverse());
		});

	}

}
