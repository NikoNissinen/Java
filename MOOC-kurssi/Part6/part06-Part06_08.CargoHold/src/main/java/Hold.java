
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
public class Hold {
    private int weight;
    private ArrayList<Suitcase> itemList;
    
    public Hold(int maxWeight) {
        this.weight = maxWeight;
        this.itemList = new ArrayList<>();
    }
    
    public void addSuitcase(Suitcase suitcase) {
        int sum = 0;
        for (Suitcase items: this.itemList) {
            sum += items.totalWeight();        
        }
        if (suitcase.totalWeight() + sum <= this.weight) {
            this.itemList.add(suitcase);
        }
    }            
    
    public String toString() {
        int sum = 0;
        for (Suitcase items: this.itemList) {
            sum += items.totalWeight();        
        }        
        return this.itemList.size() + " suitcases (" + sum + " kg)";
    }
    
    public void printItems() {
        for (Suitcase items: this.itemList) {
            items.printItems();
        }
    }
    
}
