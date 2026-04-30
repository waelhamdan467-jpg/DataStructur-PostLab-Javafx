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

public class Lab4cursorArray extends Tab {
	private TextArea arealab4;
	private CursorArray<String> cursorarray;

	public Lab4cursorArray() {
		super("Lab 4");
		cursorarray = new CursorArray<>(10);
		int lolo = cursorarray.createList();

		arealab4 = new TextArea();
		arealab4.setPrefSize(600, 350);
		arealab4.setWrapText(true);
		arealab4.setEditable(false);
		arealab4.setPadding(new Insets(8));
		arealab4.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab4);
		textarea.setPadding(new Insets(0, 30, 90, 30));

		BorderPane popo1 = new BorderPane();

		Label linsertf = new Label("Insert first:");
		linsertf.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		linsertf.setPrefWidth(80);
		TextField tinsertf = new TextField();
		Button buttoninsertf = new Button("Click");
		buttoninsertf.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hinsertf = new HBox(20, linsertf, tinsertf, buttoninsertf);

		Label linsert = new Label("Insert last:");
		linsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		linsert.setPrefWidth(80);
		TextField tinsert = new TextField();
		Button buttoninsert = new Button("Click");
		buttoninsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hinsetl = new HBox(20, linsert, tinsert, buttoninsert);

		Label lsearch = new Label("Search:");
		lsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		lsearch.setPrefWidth(80);
		TextField tsearch = new TextField();
		Button buttonsearch = new Button("Click");
		buttonsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hsearch = new HBox(20, lsearch, tsearch, buttonsearch);

		Button buttondelet = new Button(" Delete ");
		buttondelet.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Label lswap = new Label("Swap 2 Node Enter: ");
		lswap.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		Label lnode1swap = new Label("Node 1: ");
		lnode1swap.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		Label lnode2swap = new Label("Node 2: ");
		lnode2swap.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		TextField tnode1swap = new TextField();
		tnode1swap.setMaxWidth(50);
		TextField tnode2swap = new TextField();
		tnode2swap.setMaxWidth(50);
		Button buttonswap2node = new Button("Click");
		buttonswap2node.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		HBox hswapnode = new HBox(20, lswap, lnode1swap, tnode1swap, lnode2swap, tnode2swap, buttonswap2node);

		Button buttonprint = new Button(" print  ");
		buttonprint.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonmergensort = new Button(" Mergen Sort ");
		buttonmergensort.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonsize = new Button("      Size        ");
		buttonsize.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		VBox vbutton = new VBox(10);
		vbutton.getChildren().addAll(buttondelet, buttonprint, buttonmergensort, buttonsize);
		vbutton.setPadding(new Insets(30));

		VBox vlab2 = new VBox(10);
		vlab2.getChildren().addAll(hinsertf, hinsetl, hsearch);
		vlab2.setPadding(new Insets(30));

		HBox hfinaly = new HBox();
		hfinaly.getChildren().addAll(vlab2, vbutton);
		// hfinaly.setPadding(new Insets(5));

		VBox vf = new VBox(0, hfinaly, hswapnode);
		vf.setPadding(new Insets(5, 0, 0, 40));

		Label title = new Label("\t\t\t\t\t\t\t\t\t    Cursor Array");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

		popo1.setTop(title);
		popo1.setCenter(vf);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#B4D6BC");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));

		setContent(popo1);

		// 1- Action to insert first a data
		buttoninsertf.setOnAction(e -> {
			String insert = tinsertf.getText().trim();
			if (insert.isEmpty()) {
				arealab4.setText("Enter a value");
			} else {
				arealab4.clear();
				cursorarray.insertAtHead(insert, lolo);
				arealab4.appendText("Insert first : \n " + insert);
				tinsertf.clear();
			}
		});

		// 2- Action to insert last data
		buttoninsert.setOnAction(e -> {
			String insert = tinsert.getText().trim();
			if (insert.isEmpty()) {
				arealab4.setText("Enter a value");
			} else {
				arealab4.clear();
				cursorarray.insertLast(insert, lolo);
				arealab4.appendText("Insert last : \n " + insert);
				tinsert.clear();
			}
		});

		// 3- Action to search a data
		buttonsearch.setOnAction(e -> {
			String search = tsearch.getText().trim();
			arealab4.clear();
			arealab4.appendText(cursorarray.search(search, lolo));
		});

		// 4- Action to delete a data
		buttondelet.setOnAction(e -> {
			arealab4.clear();
			arealab4.appendText(cursorarray.deleteFirst(lolo));
		});

		// 5- Action to merge sort data
		buttonmergensort.setOnAction(e -> {
			arealab4.clear();
			arealab4.appendText(cursorarray.mergeSort(lolo));
			arealab4.clear();
			arealab4.appendText(cursorarray.traverseList(lolo));
		});

		// 6- Action to display a data
		buttonsize.setOnAction(e -> {
			arealab4.clear();
			arealab4.appendText(cursorarray.size(lolo));
		});

		// 8- Action to Swap 2 Node
		buttonswap2node.setOnAction(e -> {
			String nono1 = tnode1swap.getText().trim();
			String nono2 = tnode2swap.getText().trim();
			arealab4.clear();
			arealab4.appendText(cursorarray.swap(lolo, nono1, nono2));
		});

		// 9- Action to print the list
		buttonprint.setOnAction(e -> {
			arealab4.clear();
			arealab4.appendText(cursorarray.traverseList(lolo));
		});
	}

}
