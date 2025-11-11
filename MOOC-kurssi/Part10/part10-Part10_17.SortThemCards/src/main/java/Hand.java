
import java.util.ArrayList;
import java.util.Collections;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jokikatuoppilas
 */
public class Hand implements Comparable<Hand> {
    private ArrayList<Card> list;
    
    public Hand() {
        this.list = new ArrayList<>();
    }
    
    public void add(Card card) {
        this.list.add(card);
    }
    
    public void print() {
        for (Card c: this.list) {
            System.out.println(c.toString());
        }
    }  
    
    public void sort() {
        Collections.sort(this.list);
    }

    @Override
    public int compareTo(Hand o) {
        int thisValue = this.list.stream()
                .map(card -> card.getValue())
                .reduce(0, (a,b) -> a += b);
        int oValue = o.list.stream()
                .map(card -> card.getValue())
                .reduce(0, (a,b) -> a += b);
        return thisValue - oValue;
    }
    
    public void sortBySuit() {
        Collections.sort(this.list, new BySuitInValueOrder());
    }
}
