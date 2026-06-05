package org.example.entities;

public class Bursa {
    String tip;
    int valoareBursa;

    public Bursa(String tip, int valoareBursa){
        this.tip = tip;
        this.valoareBursa = valoareBursa;
    }

    public int getValoareBursa() {
        return valoareBursa;
    }

    public String getTip() {
        return tip;
    }
}
