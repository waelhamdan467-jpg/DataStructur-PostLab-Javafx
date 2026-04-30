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

public class Lab7BST extends Tab {

	TextArea arealab7;

	public Lab7BST() {
		super("Lab 7");

		BST<String> bst = new BST<String>();

		arealab7 = new TextArea();
		arealab7.setPrefSize(600, 350);
		arealab7.setWrapText(true);
		arealab7.setEditable(false);
		arealab7.setPadding(new Insets(8));
		arealab7.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab7);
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

		Label ldepth = new Label("depth:");
		ldepth.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		ldepth.setPrefWidth(50);
		TextField tdepth = new TextField();
		Button buttondepth = new Button("Click");
		buttondepth.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hdepth = new HBox(20, ldepth, tdepth, buttondepth);

		Button buttoninorder = new Button("In Order Traversal");
		buttoninorder.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonpreorder = new Button("Pre Order Traversal");
		buttonpreorder.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonpostorder = new Button("Post Order Traversal");
		buttonpostorder.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonleafnumber = new Button("Number of Leaves");
		buttonleafnumber.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		Button buttonheight = new Button("Height");
		buttonheight.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		VBox vbutton = new VBox(10);
		vbutton.getChildren().addAll(buttoninorder, buttonpreorder, buttonpostorder, buttonleafnumber, buttonheight);
		vbutton.setPadding(new Insets(30));

		VBox vlab2 = new VBox(10);
		vlab2.getChildren().addAll(hinsert, hsearch, hdelet, hdepth);
		vlab2.setPadding(new Insets(30));

		HBox hfinaly = new HBox(30);
		hfinaly.getChildren().addAll(vlab2, vbutton);
		hfinaly.setPadding(new Insets(5));

		Label title = new Label("\t\t\t\t\t\t\t\t\tBinary Search Tree");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

		popo1.setTop(title);
		popo1.setCenter(hfinaly);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#5B9BD5");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));

		setContent(popo1);

		// 1- Action to insert
		buttoninsert.setOnAction(e -> {
			String insert = tinsert.getText().trim();
			if (insert.isEmpty()) {
				arealab7.setText("Enter a value");
			} else {
				arealab7.clear();
				bst.insert(insert);
				arealab7.appendText("Insert : \n " + insert);
				tinsert.clear();
			}

		});

		// 2- Action to search
		buttonsearch.setOnAction(e -> {
			String search = tsearch.getText().trim();
			arealab7.clear();
			boolean res = bst.search(search);

			if (res) {
				arealab7.appendText("The item ( " + search + " ) is found");
				tsearch.clear();
			} else {
				arealab7.appendText("The item ( " + search + " ) is not found");
				tsearch.clear();
			}

		});

		// 3- Action to Delete
		buttondelet.setOnAction(e -> {
			String delet = tdelet.getText().trim();
			arealab7.clear();

			TNode<String> result = bst.Delete(delet);

			if (result != null) {
				arealab7.appendText("The item ( " + delet + " ) is Deleted");
				tdelet.clear();
			} else {
				arealab7.appendText("The item ( " + delet + " ) is not found");
				tdelet.clear();
			}
		});

		// 4- Action to depth
		buttondepth.setOnAction(e -> {
			String input = tdepth.getText().trim();
			arealab7.clear();

			if (input.isEmpty()) {
				arealab7.appendText("Please enter a value.\n");
				return;
			}

			int level = bst.depth(input);

			if (level != -1) {
				arealab7.appendText("The depth of node (" + input + ") is: " + level + "\n");
			} else {
				arealab7.appendText("The node (" + input + ") is not found in the tree!!!!\n");
			}

			tdepth.clear();

		});

		// 5- Action to print in Order Traversal
		buttoninorder.setOnAction(e -> {
			arealab7.clear();
			arealab7.appendText(bst.InOrderTraversal());
		});

		// 6- Action to print pre Order Traversal
		buttonpreorder.setOnAction(e -> {
			arealab7.clear();
			arealab7.appendText(bst.PreOrderTraversal());
		});

		// 7- Action to print Post Order Traversal
		buttonpostorder.setOnAction(e -> {
			arealab7.clear();
			arealab7.appendText(bst.PostOrderTraversal());
		});

		// 8- Action to display Height
		buttonheight.setOnAction(e -> {
			arealab7.clear();
			arealab7.appendText("The Height Tree is: " + bst.height());
		});

		// 9- Action to display number of leaf
		buttonleafnumber.setOnAction(e -> {
			arealab7.clear();
			arealab7.appendText("The Number of Leavs is: " + bst.countLeaf());
		});

	}

}
