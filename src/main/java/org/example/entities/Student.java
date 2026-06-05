package org.example.entities;

import org.example.entities.Specializare;

public class Student {
   public Specializare specializare;
    String nume;
    String prenume;
    String email;
    String parola;
    public int anDeInceput;

    public Student(Specializare specializare, String nume, String prenume, String email, String parola, int anDeInceput){
        this.specializare = specializare;
        this.nume = nume;
        this.prenume = prenume;
        this.email = email;
        this.parola = parola;
        this.anDeInceput = anDeInceput;
    }

    public String getNume() {
        return nume;
    }

    public String getPrenume() {
        return prenume;
    }
}
