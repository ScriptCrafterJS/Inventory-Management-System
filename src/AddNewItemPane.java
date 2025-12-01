import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AddNewItemPane extends GridPane {

	Label lblBrand = new Label("Brand");
	Label lblType = new Label("Type");
	Label lblQuantity = new Label("Quantity");
	Label lblPrice = new Label("Price");
	private Label lblBrandName = new Label("Brand Name");

	private HBox box1;
	private RadioButton rbYes;
	private RadioButton rbNo;

	TextField tfbox1;
	TextField tfbox2;
	TextField tfbox3;
	TextField tfbox4;
	TextField tfbox5;

	HBox box2;
	Button btSave;
	Button btCancel;

	private Font font;

	Stage cannotFindAleartStage;
	Stage incorrectValuesAleartStage;
	Stage allFieldsAleartStage;
	Stage stageSuccess;
	Stage addNewItemStage;
	Succsess success;
	
	CannotFindItemAleart cannotFindItemAleart;
	IncorrectValuesAleart incorrectValuesAleart;
	AllFieldsFilledAleart allFieldsFilledAleart;

	InventoryDriver obj;
	
	public AddNewItemPane() {

	}

	public AddNewItemPane(InventoryDriver obj) {
		this.obj = obj;

		lblType.setStyle("-fx-font-weight:bold;");
		lblQuantity.setStyle("-fx-font-weight:bold;");
		lblBrand.setStyle("-fx-font-weight:bold;");
		lblPrice.setStyle("-fx-font-weight:bold;");
		lblBrandName.setStyle("-fx-font-weight:bold;");

		box1 = new HBox(30);
		rbYes = new RadioButton("Yes");
		rbNo = new RadioButton("No");

		ToggleGroup group = new ToggleGroup();
		rbYes.setToggleGroup(group);
		rbNo.setToggleGroup(group);
		rbYes.setSelected(true);
		box1.getChildren().addAll(rbYes, rbNo);

		tfbox1 = new TextField();
		tfbox1.setStyle("-fx-text-fill: green;");
		tfbox2 = new TextField();
		tfbox2.setStyle("-fx-text-fill: green;");
		tfbox3 = new TextField();
		tfbox3.setStyle("-fx-text-fill: green;");
		tfbox4 = new TextField();
		tfbox4.setStyle("-fx-text-fill: green;");

		box2 = new HBox(10);
		btSave = new Button("Save");
		btSave.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btCancel = new Button("Cancel");
		btCancel.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		box2.getChildren().addAll(btSave, btCancel);
		box2.setAlignment(Pos.BASELINE_RIGHT);

		add(lblBrand, 0, 0);
		add(box1, 1, 0);
		add(lblType, 0, 1);
		add(tfbox1, 1, 1);
		add(lblQuantity, 0, 2);
		add(tfbox2, 1, 2);
		add(lblPrice, 0, 3);
		add(tfbox3, 1, 3);
		add(lblBrandName, 0, 4);
		add(tfbox4, 1, 4);
		add(box2, 1, 5);

		// this font is used for the red warning text coming the add new item window.
		font = Font.font("Cambria", 16);

		setPadding(new Insets(10, 10, 10, 10));
		setHgap(30);
		setVgap(10);
		setStyle("-fx-background-color:#c0c0c0;");

		stageSuccess = new Stage();
		success = new Succsess();
		Scene successScene = new Scene(success, 250, 100);
		stageSuccess.setScene(successScene);
		stageSuccess.setTitle("Success");
		stageSuccess.setResizable(false);

		cannotFindAleartStage = new Stage();
		cannotFindItemAleart = new CannotFindItemAleart();
		Scene aleartScene = new Scene(cannotFindItemAleart, 250, 100);
		cannotFindAleartStage.setScene(aleartScene);
		cannotFindAleartStage.setTitle("warning");
		cannotFindAleartStage.setResizable(false);

		incorrectValuesAleartStage = new Stage();
		incorrectValuesAleart = new IncorrectValuesAleart();
		Scene aleartScene2 = new Scene(incorrectValuesAleart, 250, 100);
		incorrectValuesAleartStage.setScene(aleartScene2);
		incorrectValuesAleartStage.setTitle("warning");
		incorrectValuesAleartStage.setResizable(false);

		allFieldsAleartStage = new Stage();
		allFieldsFilledAleart = new AllFieldsFilledAleart();
		Scene aleartScene3 = new Scene(allFieldsFilledAleart, 250, 100);
		allFieldsAleartStage.setScene(aleartScene3);
		allFieldsAleartStage.setTitle("warning");
		allFieldsAleartStage.setResizable(false);

		AddButtonHandler addhandler = new AddButtonHandler();
		obj.btAdd.setOnAction(addhandler);

		RadioButtonhandler rbhandler = new RadioButtonhandler();
		rbYes.setOnAction(rbhandler);
		rbNo.setOnAction(rbhandler);

		SaveButtonHandler saveHandler = new SaveButtonHandler();
		btSave.setOnAction(saveHandler);

		CancelButtonHandler cancelHandler = new CancelButtonHandler();
		btCancel.setOnAction(cancelHandler);

	}

	class AddButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			rbYes.setSelected(true);
			lblBrandName.setVisible(true);
			tfbox4.setVisible(true);
			addNewItemStage = new Stage();
			addNewItemStage.setScene(obj.addNewItemScene);
			addNewItemStage.setTitle("Add New Item");
			addNewItemStage.show();
		}

	}

	class RadioButtonhandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent arg0) {
			if (rbYes.isSelected()) {
				lblBrandName.setVisible(true);
				tfbox4.setVisible(true);
			} else {
				lblBrandName.setVisible(false);
				tfbox4.setVisible(false);
			}
		}

	}

	class SaveButtonHandler implements EventHandler<ActionEvent> {

		SuccessesButtonHandler successHandler = new SuccessesButtonHandler();
		CannotFindTypeButtonHandler okHandler = new CannotFindTypeButtonHandler();
		IncorrectValueButtonHandler okHandler2 = new IncorrectValueButtonHandler();
		AllFieldsButtonHandler okHandler3 = new AllFieldsButtonHandler();

		@Override
		public void handle(ActionEvent arg0) {
			if (InventoryDriver.store.error != null) {//To save the next item correctly (not misunderstand with previous error)
				getChildren().remove(InventoryDriver.store.error);
				InventoryDriver.store.error = null;
			}
			if (rbYes.isSelected()) {
				if (!tfbox1.getText().isEmpty() && !tfbox4.getText().isEmpty()) {
					try {
						InventoryDriver.store.newItem(tfbox4.getText(), tfbox1.getText(),
								Integer.parseInt(tfbox2.getText()), Double.parseDouble(tfbox3.getText()));
						if (InventoryDriver.store.error == null) {
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
							tfbox1.clear();
							tfbox2.clear();
							tfbox3.clear();
							tfbox4.clear();
						}
					} catch (IllegalArgumentException e) {
						incorrectValuesAleartStage.show();
						incorrectValuesAleart.btOk.setOnAction(okHandler2);
					}
				} else {
					allFieldsAleartStage.show();
					allFieldsFilledAleart.btOk.setOnAction(okHandler3);
				}
			} else {
				if (!tfbox1.getText().isEmpty()) {
					try {
						InventoryDriver.store.newItem(tfbox1.getText(), Integer.parseInt(tfbox2.getText()),
								Double.parseDouble(tfbox3.getText()));
						if (InventoryDriver.store.error == null) {
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
							tfbox1.clear();
							tfbox2.clear();
							tfbox3.clear();
							tfbox4.clear();
						}
					} catch (IllegalArgumentException e) {
						incorrectValuesAleartStage.show();
						incorrectValuesAleart.btOk.setOnAction(okHandler2);
					}
				} else {
					allFieldsAleartStage.show();
					allFieldsFilledAleart.btOk.setOnAction(okHandler3);
				}
			}
			if (InventoryDriver.store.error != null) {
				InventoryDriver.store.error.setFont(font);
				InventoryDriver.store.error.setTextFill(Color.rgb(245, 30, 30));
				setColumnSpan(InventoryDriver.store.error, 2);
				add(InventoryDriver.store.error, 0, 7);
			}
		}

		class CannotFindTypeButtonHandler implements EventHandler<ActionEvent> {
			@Override
			public void handle(ActionEvent arg0) {
				cannotFindAleartStage.close();
			}
		}

		class IncorrectValueButtonHandler implements EventHandler<ActionEvent> {
			@Override
			public void handle(ActionEvent arg0) {
				incorrectValuesAleartStage.close();
			}
		}

		class AllFieldsButtonHandler implements EventHandler<ActionEvent> {
			@Override
			public void handle(ActionEvent arg0) {
				allFieldsAleartStage.close();
			}
		}

		class SuccessesButtonHandler implements EventHandler<ActionEvent> {
			@Override
			public void handle(ActionEvent arg0) {
				stageSuccess.close();
				if (InventoryDriver.store.error != null) {
					getChildren().remove(InventoryDriver.store.error);
					InventoryDriver.store.error = null;
				}
			}
		}
	}

	class CancelButtonHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent arg0) {//return everything to normal settings 
			tfbox1.clear();
			tfbox2.clear();
			tfbox3.clear();
			tfbox4.clear();
			if (InventoryDriver.store.error != null)
				getChildren().remove(InventoryDriver.store.error);
			addNewItemStage.close();
		}
	}
}
