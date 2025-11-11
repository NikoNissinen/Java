
import java.util.ArrayList;
import java.util.List;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Hideout<T> {
    private List<T> value;
    
    public Hideout() {
        this.value = new ArrayList<>();
    }
    
    public void putIntoHideout(T toHide) {
        if (!(this.value.isEmpty())) {
            this.value.clear();
        }
        this.value.add(toHide);
    }
    
    public T takeFromHideout() {
        if (this.value.isEmpty()) {
            return null;
        }
        T toTake = this.value.get(0);
        this.value.clear();
        return toTake;
        
    }
    
    public boolean isInHideout() {
        return !(this.value.isEmpty());
    }
    
}
