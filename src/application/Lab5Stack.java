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

public class Lab5Stack extends Tab {

	TextArea arealab5;

	public Lab5Stack() {
		super("Lab5");

		ArrayStack<String> stack = new ArrayStack<String>(100);

		arealab5 = new TextArea();
		arealab5.setPrefSize(600, 350);
		arealab5.setWrapText(true);
		arealab5.setEditable(false);
		arealab5.setPadding(new Insets(8));
		arealab5.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab5);
		textarea.setPadding(new Insets(0, 30, 90, 30));
		BorderPane popo1 = new BorderPane();

		Label linsert = new Label("Puch:");
		linsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		linsert.setPrefWidth(50);
		TextField tinsert = new TextField();
		Button buttoninsert = new Button("Click");
		buttoninsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hinsert = new HBox(20, linsert, tinsert, buttoninsert);

		Button buttonpop = new Button("Pop");
		buttonpop.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttonpeek = new Button("Peek");
		buttonpeek.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttonprint = new Button("    Print   ");
		buttonprint.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttontempty = new Button("    isEmpty   ");
		buttontempty.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttontclear = new Button(" Clear ");
		buttontclear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		VBox v1 = new VBox(20);
		v1.getChildren().addAll(buttonpop, buttonpeek, buttontclear);

		VBox v2 = new VBox(20);
		v2.getChildren().addAll(buttonprint, buttontempty);

		HBox hbutton = new HBox(60);
		hbutton.getChildren().addAll(v1, v2);

		VBox vbutton = new VBox(20);
		vbutton.getChildren().addAll(hinsert, hbutton);
		vbutton.setPadding(new Insets(30));

		Label title = new Label("\t\t\t\t\t\t\t\t \tStack");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 18px;");

		popo1.setTop(title);
		popo1.setCenter(vbutton);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#FBED85");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));
		setContent(popo1);

		// Action to button insert a stack
		buttoninsert.setOnAction(e -> {
			arealab5.clear();
			String puch = tinsert.getText().trim();
			if (puch.isEmpty()) {
				arealab5.setText("The Text is Empty, Enter a Value to push to the Stack");
				tinsert.clear();
			} else {
				stack.puch(puch);
				arealab5.setText("Puch : " + puch);
				tinsert.clear();
			}
		});

		// Action to button pop the stack
		buttonpop.setOnAction(e -> {
			arealab5.clear();
			tinsert.clear();
			String value = stack.pop();
			if (value == null) {
				arealab5.setText("The Stack is Empty !!!");
			} else {
				arealab5.setText("The Value " + value + " is Deleted");
			}
		});

		// Action to button peek the stack
		buttonpeek.setOnAction(e -> {
			arealab5.clear();
			tinsert.clear();
			String value = stack.peek();
			if (value == null) {
				arealab5.setText("The Stack is Empty !!!");
			} else {
				arealab5.setText("The Value " + value + " is the First Element in Stack");
			}
		});

		// Action to button is Empty the Stack
		buttontempty.setOnAction(e -> {
			arealab5.clear();
			tinsert.clear();
			if (stack.isEmpty()) {
				arealab5.setText("The Stack is Empty !!!");
			} else {
				arealab5.setText("The Stack is Not Empty !!!");
			}
		});

		// Action to button the clear Stack
		buttontclear.setOnAction(e -> {
			arealab5.clear();
			tinsert.clear();
			stack.clear();
			arealab5.setText("The Stack has been Cleaned");

		});

		// Action to print the stack
		buttonprint.setOnAction(e -> {
			arealab5.clear();
			tinsert.clear();
			arealab5.setText(stack.toString());

		});
	}

}
