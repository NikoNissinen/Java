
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
public class Suitcase {
    private ArrayList<Item> itemList;
    private int maxWeight;
    
    
    public Suitcase(int maxweight) {
        this.itemList = new ArrayList<>();
        this.maxWeight = maxweight;
    }
    
    public void addItem(Item item) {
        int sum = 0;
        for (Item items: this.itemList) {
            sum += items.getWeight();        
        }
        if (item.getWeight() + sum <= this.maxWeight) {
            this.itemList.add(item);
        }
    }
    
    public String toString() {
        if (this.itemList.isEmpty()) {
            return "no items (0 kg)";
        }
        
        int sum = 0;
        int counter = 0;
        for (Item item: this.itemList) {
            sum += item.getWeight();
            counter++;            
        }
        if (this.itemList.size() == 1) {
            return counter + " item (" + sum + " kg)";
        }
        
        return counter + " items (" + sum + " kg)";
    }
    
    public void printItems() {
        for (Item item: this.itemList) {
            System.out.println(item);
        }
    }
    
    public int totalWeight() {
        int sum = 0;
        for (Item item: this.itemList) {
            sum += item.getWeight();
        }
        return sum;
    }
    
    public Item heaviestItem() {
        if (this.itemList.isEmpty()) {
            return null;
        }
        Item heaviest = this.itemList.get(0);
        for (Item item: this.itemList) {
            if (item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }             
        }
        return heaviest;
    }
    
    
}
