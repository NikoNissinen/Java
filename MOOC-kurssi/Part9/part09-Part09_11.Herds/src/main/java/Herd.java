
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Herd implements Movable {
    private ArrayList<Movable> herdList;
    
    public Herd() {
        this.herdList = new ArrayList<>();
    }                        
    
    @Override
    public void move(int dx, int dy) {
        for (Movable thing: this.herdList) {
            thing.move(dx, dy);
        }
    }
    
    @Override
    public String toString() {
        String toReturn = "";
        for (Movable thing: this.herdList) {
            toReturn += thing + "\n";
        }
        return toReturn;
    }
    
    public void addToHerd(Movable movable) {
        this.herdList.add(movable);
    }
    
}
