
import java.util.HashMap;
import java.util.Map;



/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class ShoppingCart {
    private Map<String, Item> itemMap;

    public ShoppingCart() {
        this.itemMap = new HashMap<>();
    }

    public void add(String product, int price) {
        if (this.itemMap.containsKey(product)) {
            this.itemMap.get(product).increaseQuantity();
        } else {
        this.itemMap.put(product, new Item(product, 1, price));
        }
    }
    
    public int price() {
        int sum = 0;
        for (Item item: this.itemMap.values()) {
            sum += item.price();
        }
        return sum;
    }
    
    public void print() {
        for (Item item: this.itemMap.values()) {
            System.out.println(item);
        }
    }
}
