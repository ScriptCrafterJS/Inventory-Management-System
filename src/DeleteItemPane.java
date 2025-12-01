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

public class DeleteItemPane extends AddNewItemPane{

	private ComboBox<String> cboSelection = new ComboBox<>();
	private Button btDelete;
	private Button btCancel;
	private Stage deleteItemStage;
	
	public DeleteItemPane(){
		
	}
	
	public DeleteItemPane(InventoryDriver obj) {
		this.obj = obj;
		
		lblType.setStyle("-fx-font-weight:bold;");
		lblQuantity.setStyle("-fx-font-weight:bold;");
		lblPrice.setStyle("-fx-font-weight:bold;");

		cboSelection.setEditable(true);
		cboSelection.getItems().addAll("Brand","Not Brand");
		
		tfbox1 = new TextField();
		tfbox2 = new TextField();
		tfbox3 = new TextField();
		tfbox4 = new TextField();
		tfbox5 = new TextField();
		
		tfbox1.setStyle("-fx-text-fill: green;");
		tfbox2.setStyle("-fx-text-fill: green;");
		tfbox3.setStyle("-fx-text-fill: green;");
		tfbox4.setStyle("-fx-text-fill: green;");
		
		btDelete = new Button("Delete");
		btDelete.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		btCancel = new Button("Cancel");
		btCancel.setStyle("-fx-border-color:gray;-fx-border-radius:6;-fx-background-color:white;");
		box2 = new HBox(10);
		box2.getChildren().addAll(btDelete,btCancel);
		
		add(cboSelection,1,0);
		
		add(lblType,0,1);
		add(tfbox1,1,1);
		
		
		add(lblQuantity,0,2);
		add(tfbox2,1,2);
		tfbox2.setEditable(false);
		
		add(lblPrice,0,3);
		add(tfbox3,1,3);
		tfbox3.setEditable(false);
		
		add(tfbox5,1,4);
		tfbox5.setVisible(false);
		
		add(box2,1,5);
		box2.setAlignment(Pos.BASELINE_RIGHT);
		
		setPadding(new Insets(10,10,10,10));
		setHgap(10);
		setVgap(10);
		setStyle("-fx-background-color:#c0c0c0;");
		
		stageSuccess = new Stage();
		success = new Succsess();
		Scene successScene = new Scene(success,250,100);
		stageSuccess.setScene(successScene);
		stageSuccess.setTitle("Success");
		stageSuccess.setResizable(false);
		
		cannotFindAleartStage = new Stage();
		cannotFindItemAleart = new CannotFindItemAleart();
		Scene aleartScene = new Scene(cannotFindItemAleart,250,100);
		cannotFindAleartStage.setScene(aleartScene);
		cannotFindAleartStage.setTitle("warning");
		cannotFindAleartStage.setResizable(false);
		
		incorrectValuesAleartStage = new Stage();
		incorrectValuesAleart = new IncorrectValuesAleart();
		Scene aleartScene2 = new Scene(incorrectValuesAleart,250,100);
		incorrectValuesAleartStage.setScene(aleartScene2);
		incorrectValuesAleartStage.setTitle("warning");
		incorrectValuesAleartStage.setResizable(false);
		
		allFieldsAleartStage = new Stage();
		allFieldsFilledAleart = new AllFieldsFilledAleart();
		Scene aleartScene3 = new Scene(allFieldsFilledAleart,250,100);
		allFieldsAleartStage.setScene(aleartScene3);
		allFieldsAleartStage.setTitle("warning");
		allFieldsAleartStage.setResizable(false);
		
		DeletePaneHandler deleteHandler = new DeletePaneHandler();
		obj.btDelete.setOnAction(deleteHandler);
		
		CboHandler searchHandler = new CboHandler();
		cboSelection.setOnAction(searchHandler);
		
		CancelButtonHandler cancelHandler = new CancelButtonHandler();
		btCancel.setOnAction(cancelHandler);
		
		DeleteButtonHandler deleteButtonHandler = new DeleteButtonHandler();
		btDelete.setOnAction(deleteButtonHandler);
		
		
	}
	
	class DeleteButtonHandler implements EventHandler<ActionEvent>{
		SuccessesButtonHandler successHandler = new SuccessesButtonHandler();
		AlertButtonHandler okHandler = new AlertButtonHandler();
		Alert2ButtonHandler okHandler2 = new Alert2ButtonHandler();
		Alert3ButtonHandler okHandler3 = new Alert3ButtonHandler();
		@Override
		
		public void handle(ActionEvent arg0) {
			if(InventoryDriver.store.error != null) {//To update the next item correctly (not misunderstand with previous error)
				getChildren().remove(InventoryDriver.store.error);
				InventoryDriver.store.error =null;
			}
			if(cboSelection.getValue().equals("Brand")) {
				if(!tfbox1.getText().isEmpty() && !tfbox4.getText().isEmpty()) {
					try {
						InventoryDriver.store.delete(tfbox4.getText(),tfbox1.getText());
						if(InventoryDriver.store.error == null) {
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
							tfbox1.clear();
							tfbox2.clear();
							tfbox3.clear();
						}
					}catch(IllegalArgumentException e) {
						incorrectValuesAleartStage.show();
						incorrectValuesAleart.btOk.setOnAction(okHandler2);
					}
				}
				else {
					allFieldsAleartStage.show();
					allFieldsFilledAleart.btOk.setOnAction(okHandler3);
				}
			}
			else if(cboSelection.getValue().equals("Not Brand")){
				if(!tfbox1.getText().isEmpty()) {
					try {
						InventoryDriver.store.delete(tfbox1.getText());
						if(InventoryDriver.store.error == null) {
							stageSuccess.show();
							success.btContinue.setOnAction(successHandler);
							tfbox1.clear();
							tfbox2.clear();
							tfbox3.clear();
						}
					}catch(IllegalArgumentException e) {
						incorrectValuesAleartStage.show();
						incorrectValuesAleart.btOk.setOnAction(okHandler2);
					}
				}
				else {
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
	
	class DeletePaneHandler implements EventHandler<ActionEvent>{

		@Override
		public void handle(ActionEvent arg0) {
			deleteItemStage = new Stage();
			deleteItemStage.setScene(obj.deleteItemScene);
			deleteItemStage.setTitle("Delete Item");
			deleteItemStage.show();
		}
	}
	
	class CboHandler implements EventHandler<ActionEvent>{

		@Override
		public void handle(ActionEvent arg0) {
			if(cboSelection.getValue().equals("Brand")) {//default settings for the combo box 
				getChildren().remove(tfbox4);//if its exists before selecting Brand option
				add(tfbox4,2,1);
			}
			else
				getChildren().remove(tfbox4);
		}
	}
	
	class CancelButtonHandler implements EventHandler<ActionEvent>{
		@Override
		public void handle(ActionEvent arg0) {
			tfbox1.setText(null);
			tfbox2.setText(null);
			tfbox3.setText(null);
			tfbox4.setText(null);
			getChildren().remove(tfbox4);
			cboSelection.setValue("");
			deleteItemStage.close();
		}
	}
	
	class AlertButtonHandler implements EventHandler<ActionEvent>{
		@Override
		public void handle(ActionEvent arg0) {
			cannotFindAleartStage.close();
		}
	}
	
	class Alert2ButtonHandler implements EventHandler<ActionEvent>{
		@Override
		public void handle(ActionEvent arg0) {
			incorrectValuesAleartStage.close();
		}
	}
	
	class Alert3ButtonHandler implements EventHandler<ActionEvent>{
		@Override
		public void handle(ActionEvent arg0) {
			allFieldsAleartStage.close();
		}
	}
	
	class SuccessesButtonHandler implements EventHandler<ActionEvent>{
		@Override
		public void handle(ActionEvent arg0) {
			stageSuccess.close();
		}	
	}
}
