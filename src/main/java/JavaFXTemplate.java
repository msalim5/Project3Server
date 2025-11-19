import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

//public class JavaFXTemplate extends Application {
//
//    private Server serverConnection;
//    private ListView<String> serverMessages;
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//
//    @Override
//    public void start(Stage primaryStage) {
//        primaryStage.setTitle("Project 3 - Server");
//
//        serverMessages = new ListView<>();
//
//        BorderPane root = new BorderPane();
//        root.setPadding(new Insets(20));
//        root.setCenter(serverMessages);
//        root.setStyle("-fx-background-color: coral");
//
//        Scene scene = new Scene(root, 600, 400);
//        primaryStage.setScene(scene);
//
//        serverConnection = new Server(data -> {
//            Platform.runLater(() -> {
//                serverMessages.getItems().add(data.toString());
//            });
//        });
//
//        primaryStage.setOnCloseRequest((WindowEvent t) -> {
//            Platform.exit();
//            System.exit(0);
//        });
//
//        primaryStage.show();
//    }
//}

public class JavaFXTemplate extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("server-home.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 600, 400);
        scene.getStylesheets().add(getClass().getResource("server-home.css").toExternalForm());

        primaryStage.setTitle("Server Home");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}