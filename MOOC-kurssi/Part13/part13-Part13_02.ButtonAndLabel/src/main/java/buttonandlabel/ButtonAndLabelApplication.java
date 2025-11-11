package buttonandlabel;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;


public class ButtonAndLabelApplication extends Application {


    public static void main(String[] args) {
        launch(ButtonAndLabelApplication.class);
    }

    @Override
    public void start(Stage window) throws Exception {
        Label labelItem = new Label("This is label");        
        Button buttonItem = new Button("Text element");
        FlowPane componentGroup = new FlowPane();
        
        componentGroup.getChildren().add(labelItem);
        componentGroup.getChildren().add(buttonItem);
        
        Scene view = new Scene(componentGroup);
        
        window.setScene(view);
        window.show();        
    }

}
