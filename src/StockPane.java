
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class StockPane extends VBox {

	private GridPane container;
	private Text text;
	private CheckBox chkFileName;
	private CheckBox chkTextArea;
	private TextField tfFileName;
	private Button btExport;
	private TextArea taReport;
	private Stage stage;
	private Button btOk;
	private Stage stockReportStage;
	private InventoryDriver obj;

	StockPane() {

	}

	StockPane(InventoryDriver obj) {
		this.obj = obj;

		text = new Text("The following options can be used to print a report");
		Font font = Font.font("Robot", FontWeight.BOLD, 20);
		text.setFont(font);

		container = new GridPane();

		chkFileName = new CheckBox("Export a copy to a file");
		chkTextArea = new CheckBox("TextArea");

		tfFileName = new TextField();
		tfFileName.setVisible(false);

		btExport = new Button("Export");
		btExport.setVisible(false);

		taReport = new TextArea();
		taReport.setVisible(false);

		container.add(chkFileName, 0, 0);
		container.add(chkTextArea, 1, 0);
		container.add(tfFileName, 0, 1);
		container.add(btExport, 0, 2);
		container.add(taReport, 1, 3);

		container.setVgap(5);
		container.setPadding(new Insets(0, 0, 0, 20));

		getChildren().addAll(text, container);

		setPadding(new Insets(10, 10, 10, 10));
		setSpacing(10);

		stage = new Stage();
		VBox box = new VBox(20);
		Text text = new Text("Please name your file in this order:\n\t\t fileName.txt");
		btOk = new Button("OK");
		box.getChildren().addAll(text, btOk);
		box.setAlignment(Pos.CENTER);
		Scene scene = new Scene(box, 300, 100);
		stage.setScene(scene);
		stage.setTitle("Alert");

		SockReportButtonHandler stockHandler = new SockReportButtonHandler();
		obj.btStock.setOnAction(stockHandler);

		CheckBoxButtonHandler checkBoxHandler = new CheckBoxButtonHandler();
		chkFileName.setOnAction(checkBoxHandler);
		chkTextArea.setOnAction(checkBoxHandler);

		ExportButtonHandler exportHandler = new ExportButtonHandler();
		btExport.setOnAction(exportHandler);
	}

	class SockReportButtonHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent arg0) {
			chkFileName.setSelected(false);
			chkTextArea.setSelected(false);
			btExport.setVisible(false);
			tfFileName.setVisible(false);
			taReport.setVisible(false);
			stockReportStage = new Stage();
			stockReportStage.setScene(obj.stockReportScene);
			stockReportStage.setTitle("Stock Report");
			stockReportStage.show();
		}

	}

	class CheckBoxButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent arg0) {
			if (chkFileName.isSelected() && chkTextArea.isSelected()) {
				btExport.setVisible(true);
				tfFileName.setVisible(true);
				taReport.setVisible(true);
			} else if (chkFileName.isSelected()) {
				btExport.setVisible(true);
				tfFileName.setVisible(true);
				taReport.setVisible(false);
			} else if (chkTextArea.isSelected()) {
				btExport.setVisible(false);
				tfFileName.setVisible(false);
				taReport.setVisible(true);
				taReport.setText(InventoryDriver.store.stockReport());
			} else {
				btExport.setVisible(false);
				tfFileName.setVisible(false);
				taReport.setVisible(false);
			}
		}
	}

	class ExportButtonHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent arg0) {
			OkButtonHandler okHandler = new OkButtonHandler();
			if (tfFileName.getText().isEmpty() || (!tfFileName.getText().endsWith(".txt"))) {
				stage.show();
				btOk.setOnAction(okHandler);
			} else {
				try {
					File file = new File(tfFileName.getText());
					PrintWriter writer = new PrintWriter(file);
					writer.append(InventoryDriver.store.stockReport());
					writer.close();
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				}
			}
		}

		class OkButtonHandler implements EventHandler<ActionEvent> {

			@Override
			public void handle(ActionEvent arg0) {
				stage.close();
			}

		}

	}

}
