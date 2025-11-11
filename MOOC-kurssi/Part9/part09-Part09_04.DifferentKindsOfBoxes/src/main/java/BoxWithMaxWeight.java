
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
public class BoxWithMaxWeight extends Box {
    private int capacity;
    private ArrayList<Item> listMaxBox;
    
    public BoxWithMaxWeight(int capacity) {
        this.capacity = capacity;
        this.listMaxBox = new ArrayList<>();
        
    }
    
    public int currentWeight() {
        int sum = 0;
        for (Item items: this.listMaxBox) {
            sum += items.getWeight();
        }
        return sum;
    }
    
    @Override
    public void add(Item item) {
        if (this.currentWeight() + item.getWeight() <= this.capacity) {
            this.listMaxBox.add(item);
        }
    }
    
    @Override
    public boolean isInBox(Item item) {
        return this.listMaxBox.contains(item);
    }    
}
