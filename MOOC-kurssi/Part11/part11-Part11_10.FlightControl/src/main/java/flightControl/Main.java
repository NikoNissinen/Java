package FlightControl;

import FlightControl.logic.FlightControl;
import FlightControl.ui.TextInterface;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        // Write the main program here. It is useful to create some classes of your own.
        
        
        FlightControl testFC = new FlightControl();
        Scanner sc = new Scanner(System.in);
                
                TextInterface ui = new TextInterface(sc, testFC);
                
                ui.start();
    }
}
