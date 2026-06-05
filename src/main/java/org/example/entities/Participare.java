package org.example.entities;

import org.example.entities.Student;
import org.example.entities.Materie;

public class Participare {
    Student student;
    Materie materie;
    Integer nota;

    public Participare(Student student, Materie materie, Integer nota){
        this.student = student;
        this.materie = materie;
        this.nota = nota;
    }

    public Student getStudent() {
        return student;
    }

    public Materie getMaterie() {
        return materie;
    }

    public Integer getNota() {
        return nota;
    }
}
