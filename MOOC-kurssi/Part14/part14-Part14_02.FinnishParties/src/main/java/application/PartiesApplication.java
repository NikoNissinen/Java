package application;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class PartiesApplication extends Application {
    
    private HashMap<String, HashMap<Integer, Double>> values;
    
    public PartiesApplication() {
        this.values = readVoterFile("partiesdata.tsv");
    }

    public static void main(String[] args) {
        launch(PartiesApplication.class);
    }

    @Override
    public void start(Stage stage) throws Exception {
        NumberAxis xAxis = new NumberAxis(1968, 2008, 4);
        NumberAxis yAxis = new NumberAxis(0, 30, 5);
        
        LineChart<Number, Number> lineChart = new LineChart(xAxis, yAxis);
        lineChart.setTitle("Relative support of the parties");
        
        values.keySet().stream().forEach(party -> {
            XYChart.Series data = new XYChart.Series();
            data.setName(party);
            values.get(party).entrySet().stream().forEach(pair -> {
                data.getData().add(new XYChart.Data(pair.getKey(), pair.getValue()));
            });
            lineChart.getData().add(data);
        });
        Scene view = new Scene(lineChart, 400, 300);
        stage.setScene(view);
        stage.show();
        
    }
    
    private HashMap<String, HashMap<Integer, Double>> readVoterFile(String filename) {            
        HashMap<String, HashMap<Integer, Double>> values1 = new HashMap<>();
        ArrayList<Integer> yearList = new ArrayList<>();
        
        try(Scanner scanner = new Scanner(Paths.get(filename))) {
            String row = scanner.nextLine();
            String[] parts = row.split("\t");
            for (int i = 1; i < parts.length; i++) {
                yearList.add(Integer.parseInt(parts[i]));
            }
            
            while (scanner.hasNext()) {
                String next = scanner.nextLine();
                parts = next.split("\t");
                String partyName = parts[0];
                HashMap<Integer, Double> map = new HashMap<>();
                for (int i = 1; i < parts.length; i++) {
                    if (!parts[i].equals("-")) {
                        int year = yearList.get(i-1);
                        String dat = parts[i];
                        double number = Double.parseDouble(dat);
                        map.put(year, number);
                    }
                }
                values1.put(partyName, map);
            }
        } catch(IOException e) {
            System.err.println("Error: " + e.toString());
        }
        return values1;
    }
}
