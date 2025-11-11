package textstatistics;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;


public class TextStatisticsApplication extends Application{


    public static void main(String[] args) {
        launch(TextStatisticsApplication.class);                
    }

    @Override
    public void start(Stage window) throws Exception {
        BorderPane layout = new BorderPane();
        HBox texts = new HBox();
        Label first = new Label("Letters: 0");
        Label second = new Label("Words: 0");
        Label third = new Label("The longest word is:");
        TextArea box = new TextArea();
        
        texts.getChildren().add(first);
        texts.getChildren().add(second);
        texts.getChildren().add(third);
        
        layout.setCenter(box);
        layout.setBottom(texts);
        
        Scene view = new Scene(layout);
        
        window.setScene(view);
        window.show();
    }

}
