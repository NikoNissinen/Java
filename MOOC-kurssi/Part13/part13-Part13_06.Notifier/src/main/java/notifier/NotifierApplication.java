package notifier;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;


public class NotifierApplication extends Application {


    public static void main(String[] args) {
        launch(NotifierApplication.class);
    }

    @Override
    public void start(Stage window) throws Exception {
        VBox layout = new VBox();
        Button button = new Button("Update");
        Label text = new Label();
        TextField textArea = new TextField();
        
        layout.getChildren().add(textArea);
        layout.getChildren().add(button);
        layout.getChildren().add(text);
        
        button.setOnAction((event) -> {
            text.setText(textArea.getText());
        });
        
        Scene scene = new Scene(layout);
        
        window.setScene(scene);
        window.show();
        
    }

}
