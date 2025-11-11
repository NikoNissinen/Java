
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
public class ChangeHistory {
    private ArrayList<Double> list;
    
    public ChangeHistory() {
        this.list = new ArrayList<>();
    }
    
    public void add(double status) {
        this.list.add(status);
    }
    
    public void clear() {
        this.list.clear();
    }
    
    @Override
    public String toString() {
        return this.list.toString();
    }
    
    public double maxValue() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double max = this.list.get(0);
        for (double value: this.list) {
            if (value > max) {
                max = value;
            }
        }
        return max;
            
    }
    
    public double minValue() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double min = this.list.get(0);
        for (double value: this.list) {
            if (value < min) {
                min = value;
            }
        }
        return min;        
    }
    
    public double average() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double value: this.list) {
            sum += value;
        }
        return (sum/this.list.size());
    }
}
