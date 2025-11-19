import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

public class ServerHomeController {

    @FXML
    private TextField portField;

    @FXML
    private Button startButton;

    private Server server;

    @FXML
    public void initialize() {
        startButton.setDisable(true);

        portField.setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        }));

        portField.textProperty().addListener((obs, oldValue, newValue) -> {
            startButton.setDisable(newValue.isEmpty());
        });
    }

    @FXML
    private void handleStartClicked() {
        int port = Integer.parseInt(portField.getText());
        server = new Server(data -> {
            System.out.println(data.toString());
        }, port);
    }
}