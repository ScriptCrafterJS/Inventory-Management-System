import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class CannotFindItemAleart extends VBox {

	Button btOk;
	private Text text;
	CannotFindItemAleart() {
		text = new Text("Cannot find item type");
		btOk = new Button("OK");
		getChildren().addAll(text, btOk);
		setAlignment(Pos.CENTER);
		setSpacing(10);
	}

}
