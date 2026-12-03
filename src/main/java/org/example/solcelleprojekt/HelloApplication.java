package org.example.solcelleprojekt;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Starts the JavaFX user interface of the solar panel program
 *
 * The class creates the program window and loads
 * the user interface from hello-view.fxml
 */
public class HelloApplication extends Application {


    /**
     * Creates and displays the main window of the program
     *
     * @param stage the primary window of the application
     * @throws IOException if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1440, 810);
        stage.setTitle("Solcelle Program");
        stage.setScene(scene);
        stage.show();
    }
}
