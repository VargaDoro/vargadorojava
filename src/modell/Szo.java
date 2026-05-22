/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modell;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Szo {
    private String fajl;
    
    public Szo(String fajl){
        this.fajl = fajl;
    }

    public Szo() {
        List<Szo>szavak = new ArrayList<>();
        try {
            List<String> sorok = Files.readAllLines(Path.of("szoveg.txt"));
            for (String sor : sorok) {
                String[]adatok=sor.split(" ");
                String fajl = adatok[0];
                szavak.add(new Szo(fajl));
            }
        } catch (IOException ex) {
            Logger.getLogger(Szo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String getFajl() {
        return fajl;
    }

    public void setFajl(String fajl) {
        this.fajl = fajl;
    }
    
    public void getR(){
        
    }
}
