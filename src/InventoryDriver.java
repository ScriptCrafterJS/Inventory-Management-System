import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

//Name: Motasem Nabil Ali
//ID: 1210341
public class InventoryDriver extends Application {

	Scene mainScene, addNewItemScene, updateItemScene, deleteItemScene, stockReportScene;

	private BorderPane container;

	Button btAdd;
	Button btModify;
	Button btDelete;
	Button btStock;

	static Inventory store = new Inventory("groceries");

	@Override
	public void start(Stage mainStage) throws Exception {
		container = new BorderPane();
		container.setStyle("-fx-background-color:#c0c0c0");
		container.setPadding(new Insets(10, 10, 10, 10));

		Label header = new Label("Inventory Management System : Comp 2311 Project, Phase 2");
		Font font = Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 22);
		header.setStyle("-fx-text-fill:#5a4d60");
		header.setFont(font);
		BorderPane.setAlignment(header, Pos.CENTER);

		// Image image = new Image("inventoryManagement.jpg");
		// ImageView showImage = new ImageView(image);
		// showImage.setFitHeight(300);
		// showImage.setFitWidth(400);
		// showImage.setRotate(40);

		HBox footer = new HBox(15);
		btAdd = new Button("Add");
		btAdd.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btModify = new Button("Modify");
		btModify.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btDelete = new Button("Delete");
		btDelete.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btStock = new Button("Stock Report");
		btStock.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		footer.getChildren().addAll(btAdd, btModify, btDelete, btStock);
		footer.setAlignment(Pos.CENTER);

		container.setTop(header);
		// container.setCenter(showImage);
		container.setBottom(footer);

		mainScene = new Scene(container, 900, 580);
		addNewItemScene = new Scene(new AddNewItemPane(this), 400, 300);
		updateItemScene = new Scene(new UpdateItemPane(this), 500, 300);
		deleteItemScene = new Scene(new DeleteItemPane(this), 500, 300);
		stockReportScene = new Scene(new StockPane(this), 700, 350);

		mainStage.setScene(mainScene);
		mainStage.setTitle("Inventory Management System");
		mainStage.show();
	}

	public static void main(String[] args) {
		try {
			File file = new File("inventoryDatabase.txt");
			Scanner input = new Scanner(file);
			while (input.hasNextLine()) {
				String line = input.nextLine();
				String[] words = line.split(" ");
				String type = null;
				String brand = null;
				double price = 0;
				int quantity = 0;
				if (words[1].equals("-")) {// condition to check if the item is brand or not ( "true" means not brand)
					type = words[0];
					// when choosing the the cell at the 5th place in the array it had comma after
					// the quantity "15," so i delete it
					quantity = Integer.parseInt(words[4].substring(0, words[4].length() - 1));
					price = Double.parseDouble(words[6].substring(1));// for deleting the $ and get the rest of the
																		// price
					store.newItem(type, quantity, price);
				} else {
					brand = words[0];
					type = words[1];
					// when choosing the the cell at the 5th place in the array it had comma after
					// the quantity "15," so i delete it
					quantity = Integer.parseInt(words[5].substring(0, words[5].length() - 1));
					price = Double.parseDouble(words[7].substring(1));// for deleting the $ and get the rest of the
																		// price
					store.newItem(brand, type, quantity, price);
				}
			}
			input.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		launch(args);
	}

}
