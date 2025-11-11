/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class ProductWarehouseWithHistory extends ProductWarehouse {
    private ChangeHistory historyList = new ChangeHistory();
    
    public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance) {
        super(productName, capacity);
        super.addToWarehouse(initialBalance);
        this.historyList.add(initialBalance);
    }
    
    @Override
    public void addToWarehouse(double amount) {
        double result = 0;
        result = (double) super.getBalance() + amount;
        this.historyList.add(result);
        super.addToWarehouse(amount);
    }
    
    @Override
    public double takeFromWarehouse(double amount) {
        double result = 0;
        result = (double) super.getBalance() - amount;
        this.historyList.add(result);
        return super.takeFromWarehouse(amount);
    }

    public String history() {
        return this.historyList.toString();
    }

    public void printAnalysis(){
        System.out.println("Product: " + this.getName());
        System.out.println("History: " + this.historyList.toString());
        System.out.println("Largest amount of product: " + this.historyList.maxValue());
        System.out.println("Smallest amount of product:" + this.historyList.minValue());
        System.out.println("Average: " + this.historyList.average());
    }
}    
