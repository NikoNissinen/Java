package smiley;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class SmileyApplication extends Application {


    public static void main(String[] args) {
        launch(SmileyApplication.class);
    }

    @Override
    public void start(Stage window) throws Exception {
        Canvas paintingCanvas = new Canvas(640, 480);
        GraphicsContext painter = paintingCanvas.getGraphicsContext2D();
        ColorPicker colorPalette = new ColorPicker();
        
        drawSmiley(painter);
        
        BorderPane layout = new BorderPane();
        
        layout.setCenter(paintingCanvas);
        layout.setRight(colorPalette);
        
        Scene view = new Scene(layout);
        
        window.setScene(view);
        window.show();
    }
    
    public void drawSmiley(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        
        gc.fillRect(170, 60, 50, 50);
        gc.fillRect(370, 60, 50, 50);
        
        gc.fillRect(120, 210, 50, 50);
        gc.fillRect(420, 210, 50, 50);
        
        gc.fillRect(170, 260, 250, 50);
    }

}
