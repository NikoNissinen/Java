
import java.util.HashMap;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class IOU {
    private HashMap<String,Double> list;
    
    public IOU() {
        this.list = new HashMap<>();
    }
    
    public void setSum(String toWhom, double amount) {
        this.list.put(toWhom, amount);
    }
    
    public double howMuchDoIOweTo(String toWhom) {
        for (String name: this.list.keySet()) {
            if (name.equalsIgnoreCase(toWhom)) {
                return this.list.get(toWhom);
            }
        }
        return 0;
    }
}
