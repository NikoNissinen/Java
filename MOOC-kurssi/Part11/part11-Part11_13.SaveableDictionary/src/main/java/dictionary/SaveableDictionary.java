/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dictionary;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Jokikatuoppilas
 */
public class SaveableDictionary {
    private Map<String, String> dictionary;
    private String filename;
    
    
    public SaveableDictionary() {
        this.dictionary = new HashMap<>();
    }
    
    public SaveableDictionary(String filename) {
        this();
        this.filename = filename;
    }
    
    
    public void add(String words, String translation) {
        if (!(this.dictionary.containsKey(words))) {
            this.dictionary.put(words, translation);
            this.dictionary.put(translation, words);
        }
    }
    
    
    public String translate(String word) {
        if (this.dictionary.containsKey(word)) {
            return this.dictionary.get(word);
        }
        return null;
        
    }
    
    public void delete(String word) {
        this.dictionary.remove(this.dictionary.get(word));
        this.dictionary.remove(word);
    }
    
    
    public boolean load() {
        try {
            Files.lines(Paths.get(this.filename))
                    .map(line -> line.split(":"))
                    .forEach(parts ->  {
                        this.dictionary.put(parts[0], parts[1]);
                        this.dictionary.put(parts[1], parts[0]);
                    });
        } catch (Exception e) {
            return false;
        }
        return true;
    }
    
    public boolean save() {
        try {
            PrintWriter writer = new PrintWriter(new File(this.filename));
            saveWords(writer);
            writer.close();
        } catch (Exception e) {
            return false;
        }
        return true;
    }
    
    private void saveWords(PrintWriter writer) throws IOException {
        List<String> allreadySaved = new ArrayList<>();
        this.dictionary.keySet().stream().forEach(word -> {
            if (allreadySaved.contains(word)) {
                return;
            }
            String pari = word + ":" + this.dictionary.get(word);
            writer.println(pari);
            allreadySaved.add(word);
            allreadySaved.add(this.dictionary.get(word));
        });
    }
}
