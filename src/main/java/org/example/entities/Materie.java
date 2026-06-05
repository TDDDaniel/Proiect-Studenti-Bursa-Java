package org.example.entities;

public class Materie {
    String nume;
    int nrCredite;
    int semestru;

    public Materie(String nume, int nrCredite, int semestru){
        this.nume = nume;
        this.nrCredite = nrCredite;
        this.semestru = semestru;
    }

    public int getNrCredite() {
        return nrCredite;
    }

    public int getSemestru() {
        return semestru;
    }

    public String getNume() {
        return nume;
    }
}
