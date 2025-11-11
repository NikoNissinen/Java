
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
public class OneItemBox extends Box {
    private ArrayList<Item> oneItemBoxList;
    
    public OneItemBox() {
        this.oneItemBoxList = new ArrayList<>();
    }

    @Override
    public void add(Item item) {
        if (this.oneItemBoxList.isEmpty()) {
            this.oneItemBoxList.add(item);
        }       
    }

    @Override
    public boolean isInBox(Item item) {
        return (this.oneItemBoxList.contains(item));
    }
    
}
