package org.example;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.entities.Bursa;
import org.example.entities.Specializare;
import org.example.entities.Student;
import org.example.entities.Participare;
import org.example.entities.Materie;
import org.example.AlgorithmInput;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.IntStream;

//import org.apache.*;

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

        //outputRezultat(rezultat);

        AlgorithmInput inputExcel = readInputFromExcel();
        Map<Student, Bursa> rezultatExcel = algoritmBurse(inputExcel);
        System.out.print("Excel: ");
        outputRezultat(rezultatExcel, inputExcel.getParticipare());
    }

    private static AlgorithmInput readInputFromExcel() {
        try (FileInputStream fis = new FileInputStream("date_burse3.xlsx");
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheetMaterii = workbook.getSheet("Materii");
            List<Materie> materii = new ArrayList<>();
            for (int i = 1; i <= sheetMaterii.getLastRowNum(); i++) {
                Row row = sheetMaterii.getRow(i);
                String nume = row.getCell(0).getStringCellValue();
                int credite = (int) row.getCell(1).getNumericCellValue();
                int semestru = (int) row.getCell(2).getNumericCellValue();
                materii.add(new Materie(nume, credite, semestru));
            }

            Sheet sheetSpec = workbook.getSheet("Specializari");
            List<Specializare> specializari = new ArrayList<>();
            for (int i = 1; i <= sheetSpec.getLastRowNum(); i++) {
                Row row = sheetSpec.getRow(i);
                if (row == null) continue;
                if (row.getCell(0) == null) continue;
                String numeSpec = row.getCell(0).getStringCellValue();
                String numeMaterie = row.getCell(1).getStringCellValue().trim();

                Specializare specializareExistenta = null;
                for (Specializare s : specializari) {
                    if (s.getNume().equals(numeSpec)) {
                        specializareExistenta = s;
                    }
                }

                Materie materieGasita = null;
                for (Materie m : materii) {
                    if (m.getNume().equals(numeMaterie)) {
                        materieGasita = m;
                    }
                }

                if (specializareExistenta == null) {
                    List<Materie> materiiSpec = new ArrayList<>();
                    if (materieGasita != null) materiiSpec.add(materieGasita);
                    specializari.add(new Specializare(numeSpec, materiiSpec));
                } else {
                    if (materieGasita != null) specializareExistenta.getMaterie().add(materieGasita);
                }
            }

            Sheet sheetStudenti = workbook.getSheet("Studenti");
            List<Student> studenti = new ArrayList<>();
            for (int i = 1; i <= sheetStudenti.getLastRowNum(); i++) {
                Row row = sheetStudenti.getRow(i);
                String numeSpec = row.getCell(0).getStringCellValue();
                String nume = row.getCell(1).getStringCellValue();
                String prenume = row.getCell(2).getStringCellValue();
                String email = row.getCell(3).getStringCellValue();
                int anDeInceput = (int) row.getCell(4).getNumericCellValue();

                Specializare spec = null;
                for (Specializare s : specializari) {
                    if (s.getNume().equals(numeSpec)) {
                        spec = s;
                    }
                }

                Student student = new Student(spec, nume, prenume, email, null, anDeInceput);
                spec.getStudenti().add(student);
                studenti.add(student);
            }

            Sheet sheetPart = workbook.getSheet("Participari");
            List<Participare> participari = new ArrayList<>();
            for (int i = 1; i <= sheetPart.getLastRowNum(); i++) {
                Row row = sheetPart.getRow(i);
                if (row == null) continue;
                if (row.getCell(0) == null) continue;
                String numeStudent = row.getCell(0).getStringCellValue();
                String prenumeStudent = row.getCell(1).getStringCellValue();
                String numeMaterie = row.getCell(2).getStringCellValue();
                int nota = (int) row.getCell(3).getNumericCellValue();

                Student student = null;
                for (Student s : studenti) {
                    if (s.getNume().equals(numeStudent) && s.getPrenume().equals(prenumeStudent)) {
                        student = s;
                    }
                }

                Materie materie = null;
                for (Materie m : materii) {
                    if (m.getNume().equals(numeMaterie)) {
                        materie = m;
                    }
                }

                participari.add(new Participare(student, materie, nota));
            }

            Sheet sheetBurse = workbook.getSheet("Burse");
            List<Bursa> burse = new ArrayList<>();

            for (int i = 1; i <= sheetBurse.getLastRowNum(); i++) {
                Row row = sheetBurse.getRow(i);
                String tip = row.getCell(0).getStringCellValue();
                int valoare = (int) row.getCell(1).getNumericCellValue();
                burse.add(new Bursa(tip, valoare));
            }

            return new AlgorithmInput(studenti, participari, burse);

        } catch (IOException e) {
            System.out.println("Eroare la citirea fisierului: ");
            return null;
        }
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

    private static void outputRezultat(Map<Student, Bursa> rezultat,  List<Participare> participari) {
        int anulCurent = Year.now().getValue();
        for (Map.Entry<Student, Bursa> entry : rezultat.entrySet()) {
            Student student = entry.getKey();
            Bursa bursa = entry.getValue();
            int anCurent = anulCurent - student.anDeInceput + 1;
            int semestruCurent = (anulCurent - student.anDeInceput) * 2;
            List<Participare> participariAle = participariStudent(student, participari);
            double medie = mediaNotelorStudentului(student, participariAle);
            boolean integralist = esteStudentulIntegralist(student, participariAle);
            if(student.anDeInceput == anulCurent){
                System.out.println("Nume:        " + student.getPrenume() + " " + student.getNume());
                System.out.println("Specializare:" + student.specializare.getNume());
                System.out.println("An de studiu:" + anCurent);
                System.out.println("Semestru:    " + (semestruCurent+1));
                System.out.println("Integralist: " + (integralist ? "Da" : "Nu"));
                //System.out.println("Medie:       " + medie);
                System.out.println("Bursa = bac o medie peste 8.50 ");
                System.out.println("");
            }else{
                System.out.println("Nume:        " + student.getPrenume() + " " + student.getNume());
                System.out.println("Specializare:" + student.specializare.getNume());
                System.out.println("An de studiu:" + anCurent);
                System.out.println("Semestru:    " + semestruCurent);
                System.out.println("Integralist: " + (integralist ? "Da" : "Nu"));
                System.out.println("Medie:       " + medie);
                System.out.println("Bursa:       " + (medie > 8 ? bursa.getTip() + " (" + bursa.getValoareBursa() + " lei)" : "NU"));
                System.out.println("");
            }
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
        if (sumaPonderi == 0) return 0;

        return (double) sumaPonderata / sumaPonderi;
    }


    private static Map<Student, Bursa> algoritmBurse(AlgorithmInput input) {
        Map<Student, Bursa> rezultat = new HashMap<>();

        for (Student student : input.getStudent()) {
            List<Participare> participariAle = participariStudent(student, input.getParticipare());

            boolean esteIntegralist = esteStudentulIntegralist(student, participariAle);

            if (!esteIntegralist) {
                for (Bursa b : input.getBursa()) {
                    if (b.getTip().equals("Sociala")) {
                        rezultat.put(student, b);
                    }
                }
                continue;
            }

            double medie = mediaNotelorStudentului(student, participariAle);

            Bursa bursaAtribuita = null;
            if (medie >= 9.50) {
                for (Bursa b : input.getBursa()) {
                    if (b.getTip().equals("Excelenta")) bursaAtribuita = b;
                }
            } else if (medie >= 8.50) {
                for (Bursa b : input.getBursa()) {
                    if (b.getTip().equals("Merit")) bursaAtribuita = b;
                }
            } else if (medie >= 7.00) {
                for (Bursa b : input.getBursa()) {
                    if (b.getTip().equals("Studiu")) bursaAtribuita = b;
                }
            } else {
                for (Bursa b : input.getBursa()) {
                    if (b.getTip().equals("Sociala")) bursaAtribuita = b;
                }
            }

            if (bursaAtribuita != null) {
                rezultat.put(student, bursaAtribuita);
            }
        }

        return rezultat;
    }
}

