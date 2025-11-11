/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package application;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jokikatuoppilas
 */
public class AverageSensor implements Sensor {
    private ArrayList<Sensor> sensorList;
    private List<Integer> averageList;
    
    public AverageSensor() {
        this.sensorList = new ArrayList<>();
        this.averageList = new ArrayList<>();
    }

    @Override
    public boolean isOn() {
        for (Sensor s: this.sensorList) {
            if (s.isOn() == false) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void setOn() {
        for (Sensor s: this.sensorList) {
            s.setOn();
        }
    }
        

    @Override
    public void setOff() {
        for (Sensor s: this.sensorList) {
            s.setOff();
        }
    }        

    @Override
    public int read() {
        if (this.sensorList.isEmpty() || this.isOn() == false) {
            throw new IllegalStateException("AverageSensor is off or there is no added sensors in the list.");
        }
        int sum = 0;
        for (Sensor s: this.sensorList) {
            sum += s.read();            
        }
        int average = sum / this.sensorList.size();
        this.averageList.add(average);
        return average;
    }
    
    public void addSensor(Sensor toAdd) {
        this.sensorList.add(toAdd);
    }
    
    public List<Integer> readings() {
        return this.averageList;        
    }    
}
