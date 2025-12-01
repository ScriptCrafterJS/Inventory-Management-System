import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class UpdateItemPane extends AddNewItemPane {
	
	private ComboBox<String> cboSelection = new ComboBox<>();
	private Button btUpdate;
	private Button btCancel;
	private Button btSearch;
	private Stage updateItemStage;

	public UpdateItemPane() {

	}

	public UpdateItemPane(InventoryDriver obj) {
		this.obj = obj;

		lblType.setStyle("-fx-font-weight:bold;");
		lblQuantity.setStyle("-fx-font-weight:bold;");
		lblPrice.setStyle("-fx-font-weight:bold;");

		cboSelection.setEditable(true);
		cboSelection.getItems().addAll("Brand", "Not Brand");

		tfbox1 = new TextField("Item Type");
		tfbox2 = new TextField();
		tfbox3 = new TextField();
		tfbox4 = new TextField("Brand Name");
		tfbox5 = new TextField();

		tfbox1.setStyle("-fx-text-fill: green;");
		tfbox2.setStyle("-fx-text-fill: green;");
		tfbox3.setStyle("-fx-text-fill: green;");
		tfbox4.setStyle("-fx-text-fill: green;");

		btSearch = new Button("Search");
		btSearch.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btUpdate = new Button("Update");
		btUpdate.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btCancel = new Button("Cancel");
		btCancel.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		box2 = new HBox(10);
		box2.getChildren().addAll(btUpdate, btCancel);

		add(cboSelection, 1, 0);

		add(lblType, 0, 1);
		add(tfbox1, 1, 1);

		add(lblQuantity, 0, 2);
		add(tfbox2, 1, 2);
		tfbox2.setEditable(false);

		add(lblPrice, 0, 3);
		add(tfbox3, 1, 3);
		tfbox3.setEditable(false);

		add(tfbox5, 1, 4);
		tfbox5.setVisible(false);

		add(box2, 1, 5);
		box2.setAlignment(Pos.BASELINE_RIGHT);

		setPadding(new Insets(10, 10, 10, 10));
		setHgap(10);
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

		ModifyHandler modifyHandler = new ModifyHandler();
		obj.btModify.setOnAction(modifyHandler);

		CboHandler searchHandler = new CboHandler();
		cboSelection.setOnAction(searchHandler);

		CancelButtonHandler cancelHandler = new CancelButtonHandler();
		btCancel.setOnAction(cancelHandler);

		SearchHandler searchButtonHandler = new SearchHandler();
		btSearch.setOnAction(searchButtonHandler);

		UpdateHandler updateButtonHandler = new UpdateHandler();
		btUpdate.setOnAction(updateButtonHandler);
	}

	class ModifyHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			tfbox4.setText("Brand Name");
			tfbox1.setText("Item Type");
			updateItemStage = new Stage();
			updateItemStage.setScene(obj.updateItemScene);
			updateItemStage.setTitle("Update Item");
			updateItemStage.show();
		}
	}

	class CboHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			if (cboSelection.getValue().equals("Brand")) {//to make the default setting of the combox 
				getChildren().removeAll(tfbox4, btSearch);
				add(tfbox4, 2, 1);
				add(btSearch, 3, 1);
				tfbox4.setText("Brand Name");
				tfbox1.setText("Item Type");
			} else if (cboSelection.getValue().equals("Not Brand")) {
				getChildren().removeAll(tfbox4, btSearch);
				add(btSearch, 2, 1);
				tfbox1.setText("Item Type");
			} else {
				getChildren().removeAll(tfbox4, btSearch);
			}
		}
	}

	class UpdateHandler implements EventHandler<ActionEvent> {
		SuccessesButtonHandler successHandler = new SuccessesButtonHandler();
		AlertButtonHandler okHandler = new AlertButtonHandler();
		Alert2ButtonHandler okHandler2 = new Alert2ButtonHandler();
		Alert3ButtonHandler okHandler3 = new Alert3ButtonHandler();

		@Override
		public void handle(ActionEvent arg0) {
			if (InventoryDriver.store.error != null) {//To update the next item correctly (not misunderstand with previous error)
				getChildren().remove(InventoryDriver.store.error);
				InventoryDriver.store.error = null;
			}
			if (cboSelection.getValue().equals("Brand")) {
				if (!tfbox1.getText().isEmpty() && !tfbox4.getText().isEmpty()) {
					try {
						InventoryDriver.store.update(tfbox4.getText(), tfbox1.getText(), Integer.parseInt(tfbox2.getText()));
						InventoryDriver.store.update(tfbox4.getText(), tfbox1.getText(), Double.parseDouble(tfbox3.getText()));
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
				} 
				else {
					allFieldsAleartStage.show();
					allFieldsFilledAleart.btOk.setOnAction(okHandler3);
				}
			} else if (cboSelection.getValue().equals("Not Brand")) {
				if (!tfbox1.getText().isEmpty()) {
					try {
						InventoryDriver.store.update(tfbox1.getText(), Integer.parseInt(tfbox2.getText()));
						InventoryDriver.store.update(tfbox1.getText(), Double.parseDouble(tfbox3.getText()));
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
			else {
				allFieldsAleartStage.show();
				allFieldsFilledAleart.btOk.setOnAction(okHandler3);
			}
		}
	}

	class SearchHandler implements EventHandler<ActionEvent> {
		SuccessesButtonHandler successHandler = new SuccessesButtonHandler();
		AlertButtonHandler okHandler = new AlertButtonHandler();
		Alert2ButtonHandler okHandler2 = new Alert2ButtonHandler();
		Alert3ButtonHandler okHandler3 = new Alert3ButtonHandler();

		@Override
		public void handle(ActionEvent arg0) {
			if (InventoryDriver.store.error != null) {//To search for the next item correctly (not misunderstand with previous error)
				getChildren().remove(InventoryDriver.store.error);
				InventoryDriver.store.error = null;
			}
			if (cboSelection.getValue().equals("Brand")) {
				if (!tfbox1.getText().isEmpty() && !tfbox4.getText().isEmpty()) {
					try {
						Item item = InventoryDriver.store.searchForItem(tfbox4.getText(), tfbox1.getText());
						if (InventoryDriver.store.error == null) {
							tfbox2.setText(Integer.toString(item.getQuantity()));
							tfbox3.setText(Double.toString(item.getPrice()));
							tfbox2.setEditable(true);
							tfbox3.setEditable(true);
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
						} else {
							cannotFindAleartStage.show();
							cannotFindItemAleart.btOk.setOnAction(okHandler);
						}
					} catch (IllegalArgumentException e) {
						incorrectValuesAleartStage.show();
						incorrectValuesAleart.btOk.setOnAction(okHandler2);
					}
				} else {
					allFieldsAleartStage.show();
					allFieldsFilledAleart.btOk.setOnAction(okHandler3);
				}
			} else if (cboSelection.getValue().equals("Not Brand")) {
				if (!tfbox1.getText().isEmpty()) {
					try {
						Item item = InventoryDriver.store.searchForItem(tfbox1.getText());
						if (InventoryDriver.store.error == null) {
							tfbox2.setText(Integer.toString(item.getQuantity()));
							tfbox3.setText(Double.toString(item.getPrice()));
							tfbox2.setEditable(true);
							tfbox3.setEditable(true);
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
						} else {
							cannotFindAleartStage.show();
							cannotFindItemAleart.btOk.setOnAction(okHandler);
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
				cannotFindAleartStage.show();
				cannotFindItemAleart.btOk.setOnAction(okHandler);
			}
		}

	}

	class CancelButtonHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent arg0) {//when logging out from the page it comes back to default setting 
			tfbox2.clear();
			tfbox3.clear();
			tfbox4.clear();
			getChildren().removeAll(tfbox4, btSearch);
			updateItemStage.close();
			cboSelection.setValue("");
		}
	}

	class AlertButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			cannotFindAleartStage.close();
		}
	}

	class Alert2ButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			incorrectValuesAleartStage.close();
		}
	}

	class Alert3ButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			allFieldsAleartStage.close();
		}
	}

	class SuccessesButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			stageSuccess.close();
		}
	}

}
