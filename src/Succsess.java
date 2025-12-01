import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class Succsess extends VBox {

	Button btContinue;
	private Font font;
	private Text text;
	private Text textL;
	private StackPane pane;
	Succsess() {
		font = Font.font("Arial", FontWeight.BOLD, 11);
		text = new Text("Success!");
		text.setFont(font);
		text.setFill(Color.rgb(37, 177, 130));
		
		pane = new StackPane();
		Circle circle = new Circle();
		circle.setRadius(15);
		circle.setFill(Color.rgb(37, 177, 130));
		
		textL = new Text("L");
		textL.setFill(Color.WHITE);
		textL.setRotate(315);
		pane.getChildren().addAll(circle, textL);

		btContinue = new Button("continue");
		btContinue.setStyle("-fx-border-radius:99;-fx-background-color:transparent;-fx-border-color:#25b182");

		getChildren().addAll(pane, text, btContinue);
		setAlignment(Pos.CENTER);
		setSpacing(5);
	}

}
