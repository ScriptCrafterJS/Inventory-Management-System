import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class IncorrectValuesAleart extends VBox {

	Button btOk;
	private Text text;
	IncorrectValuesAleart() {
		text = new Text("Please enter the values corrctly");
		btOk = new Button("OK");
		getChildren().addAll(text, btOk);
		setAlignment(Pos.CENTER);
		setSpacing(10);
	}

}
