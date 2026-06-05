package org.example;

import org.example.entities.Bursa;
import org.example.entities.Specializare;
import org.example.entities.Student;
import org.example.entities.Participare;
import org.example.entities.Materie;
import org.example.AlgorithmInput;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {
        AlgorithmInput input = readInput();
        Student student = input.getStudent().getFirst();
        System.out.println(
                semestrePentruCalculIntegralist(student)
        );
        System.out.println(
                semesterPentruCalculMedie(student)
        );
        System.out.println(
                esteStudentulIntegralist(
                        student,
                        participariStudent(
                                student,
                                input.getParticipare())
                ));

        Map<Student, Bursa> rezultat = algoritmBurse(input);

        outputRezultat(rezultat);
    }


    private static AlgorithmInput readInput() {
        List<Materie> listaMaterii = List.of(
                new Materie(
                        "Matematica",
                        5,
                        1
                ),
                new Materie(
                        "OOP",
                        4,
                        2
                )
        );

        Specializare calculatoare = new Specializare(
                "Calculatoare",
                listaMaterii
        );

        Student student1 = new Student(
                calculatoare,
                "Turcu",
                "Daniel",
                null,
                null,
                2020
        );

        List<Student> listaStudenti = List.of(
                student1
        );

        calculatoare.getStudenti().add(student1);

        List<Participare> participareList = new ArrayList<>();

        for (Student student : listaStudenti) {
            Specializare specializare = student.specializare;
            for (Materie materie : specializare.getMaterie()) {
                Participare participare = new Participare(
                        student,
                        materie,
                        10
                );
                participareList.add(participare);
            }
        }

        List<Bursa> listaBurse = List.of(
                new Bursa("Excelenta", 1000),
                new Bursa("Merit", 700),
                new Bursa("Studiu", 500),
                new Bursa("Sociala", 400)
        );

        return new AlgorithmInput(listaStudenti, participareList, listaBurse);
    }

    private static void outputRezultat(Map<Student, Bursa> rezultat) {
        for (Map.Entry<Student, Bursa> entry : rezultat.entrySet()) {
            Student student = entry.getKey();
            Bursa bursa = entry.getValue();
            System.out.println(student.getPrenume() +
                    " " +
                    student.getNume() +
                    " - " +
                    student.specializare.getNume() +
                    " - " +
                    bursa.getTip());
        }
    }

    private static Map<Student, Bursa> algoritmBurse(
            List<Student> listaStudenti,
            List<Participare> listaParticipare,
            List<Bursa> listaBurse) {
        Map<Student, Bursa> rezultat = new HashMap<>();

        rezultat.put(listaStudenti.getFirst(), listaBurse.getFirst());

        return rezultat;
    }

    public static List<Participare> participariStudent(
            Student student,
            List<Participare> participari) {
        return participari.stream()
                .filter(
                        participare -> participare.getStudent().equals(student))
                .toList();
    }

    public static List<Integer> semestrePentruCalculIntegralist(Student student) {
        int currentYear = Year.now().getValue();
        int numarSemestre = (currentYear - student.anDeInceput) * 2;
        return IntStream.iterate(1, i -> i + 1)
                .limit(numarSemestre)
                .boxed()
                .toList();
    }

    public static List<Integer> semesterPentruCalculMedie(Student student) {
        int currentYear = Year.now().getValue();
        int numarSemestre = (currentYear - student.anDeInceput) * 2;
        if (numarSemestre == 0)
            return List.of();
        return List.of(numarSemestre - 1, numarSemestre);

    }

    public static boolean esteStudentulIntegralist(
            Student student,
            List<Participare> participariStudent) {
        List<Integer> semestre = semestrePentruCalculIntegralist(student);
        List<Participare> participariValide =
                participariStudent.stream()
                        .filter(participare ->
                                semestre.contains(
                                        participare.getMaterie().getSemestru()
                                )
                        ).toList();
        for (Participare participare : participariValide) {
            if (participare.getNota() == null || participare.getNota() <= 4) {
                return false;
            }
        }
        return true;
    }

    public static double mediaNotelorStudentului(
            Student student,
            List<Participare> participariStudent) {
        List<Integer> semestre = semesterPentruCalculMedie(student);
        List<Participare> participariValide = participariStudent.stream()
                .filter(participare -> semestre.contains(
                                participare.getMaterie().getSemestru()
                        )
                ).toList();
        int sumaPonderata = participariValide
                .stream()
                .map(participare ->
                        participare.getNota() *
                                participare.getMaterie().getNrCredite()
                )
                .reduce(0, Integer::sum);

        int sumaPonderi = participariValide
                .stream()
                .map(participare ->
                        participare.getMaterie().getNrCredite()
                )
                .reduce(0, Integer::sum);
        return (double) sumaPonderata / sumaPonderi;
    }


    private static Map<Student, Bursa> algoritmBurse(AlgorithmInput input) {
        Map<Student, Bursa> rezultat = new HashMap<>();

        rezultat.put(input.getStudent().getFirst(), input.getBursa().getFirst());
        return rezultat;
    }
}

