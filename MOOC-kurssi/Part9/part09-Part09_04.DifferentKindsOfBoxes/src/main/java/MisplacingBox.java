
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
public class MisplacingBox extends Box {
    private ArrayList<Item> misplacedBoxList;
    
    public MisplacingBox() {
        this.misplacedBoxList = new ArrayList<>();
    }

    @Override
    public void add(Item item) {
        this.misplacedBoxList.add(item);
    }

    @Override
    public boolean isInBox(Item item) {
        return false;
    }
    
}
