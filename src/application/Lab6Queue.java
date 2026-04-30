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

public class Lab6Queue extends Tab {

	TextArea arealab6;

	public Lab6Queue() {
		super("Lab6");

		LinkQueue<String> ququ = new LinkQueue<>();

		arealab6 = new TextArea();
		arealab6.setPrefSize(600, 350);
		arealab6.setWrapText(true);
		arealab6.setEditable(false);
		arealab6.setPadding(new Insets(8));
		arealab6.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab6);
		textarea.setPadding(new Insets(0, 30, 90, 30));
		BorderPane popo1 = new BorderPane();

		Label linsert = new Label("enqueue:");
		linsert.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		linsert.setPrefWidth(60);
		TextField tinsert = new TextField();
		Button buttonenqueue = new Button("Click");
		buttonenqueue.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hinsert = new HBox(20, linsert, tinsert, buttonenqueue);

		Button buttondequeue = new Button("dequeue");
		buttondequeue.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttongetfront = new Button("get front");
		buttongetfront.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttonprint = new Button("    Print   ");
		buttonprint.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttontempty = new Button("    isEmpty   ");
		buttontempty.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		Button buttontclear = new Button(" Clear ");
		buttontclear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");

		VBox v1 = new VBox(20);
		v1.getChildren().addAll(buttondequeue, buttongetfront, buttontclear);

		VBox v2 = new VBox(20);
		v2.getChildren().addAll(buttonprint, buttontempty);

		HBox hbutton = new HBox(60);
		hbutton.getChildren().addAll(v1, v2);

		VBox vbutton = new VBox(20);
		vbutton.getChildren().addAll(hinsert, hbutton);
		vbutton.setPadding(new Insets(30));

		Label title = new Label("\t\t\t\t\t\t\t\t \tQueue");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 18px;");

		popo1.setTop(title);
		popo1.setCenter(vbutton);
		popo1.setBottom(textarea);

		Color backgroundColortab2 = Color.web("#F6BC94");
		popo1.setBackground(new Background(new BackgroundFill(backgroundColortab2, null, null)));
		setContent(popo1);

		// Action to button enqueue to Queue
		buttonenqueue.setOnAction(e -> {
			arealab6.clear();
			String enqueue = tinsert.getText().trim();
			if (enqueue.isEmpty()) {
				arealab6.setText("The Text is Empty, Enter a Value to enqueue to the Queue");
				tinsert.clear();
			} else {
				ququ.enqueue(enqueue);
				arealab6.setText("enqueue : " + enqueue);
				tinsert.clear();
			}
		});

		// Action to button dequeue to Queue
		buttondequeue.setOnAction(e -> {
			arealab6.clear();
			tinsert.clear();
			String value = ququ.dequeue();
			if (value == null) {
				arealab6.setText("The Queue is Empty !!!");
			} else {
				arealab6.setText("The Value " + value + " is Deleted");
			}
		});

		// Action to button get front to Queue
		buttongetfront.setOnAction(e -> {
			arealab6.clear();
			tinsert.clear();
			String value = ququ.getfront();
			if (value == null) {
				arealab6.setText("The Queue is Empty !!!");
			} else {
				arealab6.setText("The Value " + value + " is the First Element in Queue");
			}
		});

		// Action to button is Empty the Queue
		buttontempty.setOnAction(e -> {
			arealab6.clear();
			tinsert.clear();
			if (ququ.isEmpty()) {
				arealab6.setText("The Queue is Empty !!!");
			} else {
				arealab6.setText("The Queue is Not Empty !!!");
			}
		});

		// Action to button the clear Queue
		buttontclear.setOnAction(e -> {
			arealab6.clear();
			tinsert.clear();
			ququ.clear();
			arealab6.setText("The Queue has been Cleaned");
		});

		// Action to print the Queue
		buttonprint.setOnAction(e -> {
			arealab6.clear();
			tinsert.clear();
			arealab6.setText(ququ.toString());
		});
	}

}
