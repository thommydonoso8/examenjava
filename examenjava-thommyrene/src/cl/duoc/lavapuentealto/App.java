package cl.duoc.lavapuentealto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/pedidos-view.fxml"));
        Scene scene = new Scene(loader.load(), 1150, 820);
        stage.setTitle("LavaPuenteAlto | Pedidos");
        stage.setMinWidth(960);
        stage.setMinHeight(420);
        stage.setScene(scene);
        stage.show();
    }
}

