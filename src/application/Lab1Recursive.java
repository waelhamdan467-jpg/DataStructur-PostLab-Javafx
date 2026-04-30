package application;

import java.util.Random;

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

public class Lab1Recursive extends Tab {
	private TextArea arealab1;

	public Lab1Recursive() {
		super("Lab 1");

		arealab1 = new TextArea();
		arealab1.setPrefSize(600, 350);
		arealab1.setWrapText(true);
		arealab1.setEditable(false);
		arealab1.setPadding(new Insets(8));
		arealab1.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		VBox textarea = new VBox(arealab1);
		textarea.setPadding(new Insets(0, 30, 90, 30));

		BorderPane root1 = new BorderPane();

		Label lreversword = new Label("Word Reverse: ");
		lreversword.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		lreversword.setPrefWidth(130);
		TextField treversword = new TextField();
		Button buttonrevers = new Button("Click");
		buttonrevers.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hlab1revers = new HBox(20, lreversword, treversword, buttonrevers);

		Label lsumdigit = new Label("Sum digit number: ");
		lsumdigit.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		lsumdigit.setPrefWidth(130);
		TextField tsumdigit = new TextField();
		Button buttonsumdigit = new Button("Click");
		buttonsumdigit.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hlab1sumdigit = new HBox(20, lsumdigit, tsumdigit, buttonsumdigit);

		Label lsearcharray = new Label("Search Array: ");
		lsearcharray.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		lsearcharray.setPrefWidth(130);
		TextField tsearcharray = new TextField();
		Button buttonsearcharray = new Button("Click");
		buttonsearcharray.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 12px;");
		HBox hsearcharray = new HBox(20, lsearcharray, tsearcharray, buttonsearcharray);

		VBox vgenerallab1 = new VBox(20);
		vgenerallab1.getChildren().addAll(hlab1revers, hlab1sumdigit, hsearcharray);
		vgenerallab1.setPadding(new Insets(20));

		// Action Reverse Word
		buttonrevers.setOnAction(e -> {
			arealab1.clear();
			String revers = treversword.getText();
			arealab1.setText("The Revers Word is : \n" + Reversword(revers));

		});

		// Action Sum Digit of Number
		buttonsumdigit.setOnAction(e -> {
			arealab1.clear();
			try {
				int sumdigit = Integer.parseInt(tsumdigit.getText());
				arealab1.setText("The sum digit is: \n" + Sumdigitnumber(sumdigit));
			} catch (Exception e2) {
				arealab1.setText(" Error !!!!!!!! ");
			}
		});

		// Action to Search of a Array
		buttonsearcharray.setOnAction(e -> {
			arealab1.clear();

			int[] array = generateSortedArray(10); // مصفوفة بحجم 10 أرقام عشوائية
			int target;

			try {
				target = Integer.parseInt(tsearcharray.getText());
			} catch (NumberFormatException ex) {
				arealab1.setText("Error! Please enter a valid number.");
				return;
			}

			// تطبيق البحث الثنائي باستخدام الريكيرجن
			boolean found = Searcharray(array, target, 0, array.length - 1);
			arealab1.setText("The number is :" + found);

		});

		Label title = new Label("\t\t\t\t\t\t\t\t\t\t   Recursive");
		title.setAlignment(Pos.CENTER);
		title.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

		root1.setTop(title);
		root1.setCenter(vgenerallab1);
		root1.setBottom(textarea);

		Color backgroundColortab1 = Color.web("#D0DEFC");
		root1.setBackground(new Background(new BackgroundFill(backgroundColortab1, null, null)));

		setContent(root1);

	}

	public String Reversword(String Word) {

		if (!Word.contains(" ")) {
			return Word;
		}
		// استخراج آخر كلمة في الجملة
		String lastword = Word.substring(Word.lastIndexOf(" ") + 1);
		// استخراج باقي الجملة بدون الكلمة الأخيرة
		String remearing = Word.substring(0, Word.lastIndexOf(" "));
		// استدعاء الميثود نفسها على الجزء المتبقي من الجملة وإعادة ترتيب الكلمات
		return lastword + " " + Reversword(remearing);
	}

	public int Sumdigitnumber(int num) {
		if (num < 10) {
			return num;
		}
		int sum = 0;
		while (num > 0) {
			sum += num % 10; // جمع آخر رقم
			num /= 10; // إزالة آخر رقم
		}
		return Sumdigitnumber(sum);
	}

	public boolean Searcharray(int[] array, int target, int left, int right) {
		if (left > right) {
			return false; // لم يتم العثور على العنصر
		}

		int mid = left + (right - left) / 2; // حساب المنتصف

		if (array[mid] == target) {
			return true; // وجدنا العنصر المطلوب

		} else if (array[mid] > target) {
			return Searcharray(array, target, left, mid - 1); // البحث في النصف الأيسر

		} else {
			return Searcharray(array, target, mid + 1, right); // البحث في النصف الأيمن
		}

	}

	public int[] generateSortedArray(int size) {
		Random rand = new Random();
		int[] arr = new int[size];

		for (int i = 0; i < size; i++) {
			arr[i] = rand.nextInt(100); // توليد أرقام عشوائية بين 0 و 99
		}

		return arr;
	}

}
