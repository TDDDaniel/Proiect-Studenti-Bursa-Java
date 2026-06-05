package org.example;

import org.example.entities.Student;
import org.example.entities.Participare;
import org.example.entities.Bursa;

import java.util.List;
import java.util.SequencedCollection;

public class AlgorithmInput {
    List<Student> student;
    List<Participare> participare;
    List<Bursa> bursa;

    public AlgorithmInput(List<Student> student, List<Participare> participare, List<Bursa> bursa){
        this.student = student;
        this.participare = participare;
        this.bursa = bursa;
    }

    public List<Student> getStudent() {
        return student;
    }

    public List<Bursa> getBursa() {
        return bursa;
    }

    public List<Participare> getParticipare() {
        return participare;
    }
}
