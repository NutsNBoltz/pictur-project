//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package pictur;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamResolution;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;


public class Main extends Application{


    public static void main(String[] args) throws IOException {

//        SwingUtilities.invokeLater(MainFrame::new);

        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        Button btn = new Button("Click Me!");

        StackPane root = new StackPane();
        root.getChildren().add(btn);

        Scene scene = new Scene(root);


        primaryStage.setScene(scene);
        primaryStage.show();
    }


    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.





}
