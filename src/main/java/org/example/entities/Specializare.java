package org.example.entities;

import java.util.ArrayList;
import java.util.List;

import org.example.entities.Student;
import org.example.entities.Materie;

public class Specializare {
    String nume;
    List<Student> studenti = new ArrayList<>(); //nu vin prin constructor
    List<Materie> materie; //deja se presupune ca sunt undeva

    public Specializare(String nume, List<Materie> materie){
        this.nume = nume;
        this.materie = materie;
    }

    public List<Materie> getMaterie() {
        return materie;
    }

    public List<Student> getStudenti() {
        return studenti;
    }

    public String getNume() {
        return nume;
    }
}
