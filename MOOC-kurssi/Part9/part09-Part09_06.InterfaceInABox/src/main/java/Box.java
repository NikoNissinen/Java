
import java.util.ArrayList;
import java.util.Objects;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Box implements Packable {
    private ArrayList<Packable> boxList;
    private double capacity;
    
    public Box(double capacity) {
        this.boxList = new ArrayList<>();
        this.capacity = capacity;
    }
    
    public void add(Packable obj) {
        if (this.weight() + obj.weight() <= this.capacity) {
            this.boxList.add(obj);            
        }
    }

    @Override
    public double weight() {
        double weight = 0;
        for (Packable item: this.boxList) {
            weight += item.weight();
        }
        return weight;
    }
    
    @Override
    public String toString() {
        return "Box: " + this.boxList.size() + " items, total weight " + this.weight() + " kg";
    }
    
}
