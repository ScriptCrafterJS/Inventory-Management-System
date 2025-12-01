import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class AllFieldsFilledAleart extends VBox {

	Button btOk;
	private Text text;
	AllFieldsFilledAleart() {
		text = new Text("All fields must be filled up");
		btOk = new Button("OK");
		getChildren().addAll(text, btOk);
		setAlignment(Pos.CENTER);
		setSpacing(10);
	}
}
