
import java.util.ArrayList;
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
public class StorageFacility {
    private HashMap<String, ArrayList<String>> dictionary;
    
    public StorageFacility() {
        this.dictionary = new HashMap<>();
    }
    
    public void add(String unit, String item) {
        this.dictionary.putIfAbsent(unit, new ArrayList<>());
        ArrayList<String> itemToGet = this.dictionary.get(unit);
        itemToGet.add(item);
    }
    
    public ArrayList<String> contents(String storageUnit) {
        this.dictionary.putIfAbsent(storageUnit, new ArrayList<>());
        return this.dictionary.get(storageUnit);
    }
    
    public void remove(String storageUnit, String item) {
        this.dictionary.get(storageUnit).remove(item);
        if (this.dictionary.get(storageUnit).isEmpty()) {
            this.dictionary.remove(storageUnit);
        }
    }

    public ArrayList<String> storageUnits(){
        ArrayList<String> sUnitsKeys = new ArrayList<>();
        for(String e: this.dictionary.keySet()){
            if(!this.dictionary.get(e).isEmpty()){
                sUnitsKeys.add(e);
            }
        }
        return sUnitsKeys;
    }
}
