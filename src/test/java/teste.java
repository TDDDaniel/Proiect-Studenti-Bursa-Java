import org.example.Main;
import org.example.entities.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class teste {

    private Materie materieS1;
    private Materie materieS2;
    private Specializare specializare;
    private Student student;

    @BeforeEach
    void setUp() {
        materieS1 = new Materie("Matematica", 5, 1);
        materieS2 = new Materie("OOP", 4, 2);
        specializare = new Specializare("Calculatoare", List.of(materieS1, materieS2));
        student = new Student(specializare, "Turcu", "Daniel", null, null, 2025);
    }
 @Test
    void esteIntegralist_toateNoteleTrecute_returneazaTrue() {
        List<Participare> participari = List.of(
                new Participare(student, materieS1, 5),
                new Participare(student, materieS2, 6)
        );
        Assertions.assertTrue(Main.esteStudentulIntegralist(student, participari));
    }

    @Test
    void esteIntegralist_notaDe4_returneazaFalse() {
        List<Participare> participari = List.of(
                new Participare(student, materieS1, 4),
                new Participare(student, materieS2, 9)
        );
        assertFalse(Main.esteStudentulIntegralist(student, participari));
    }

    @Test
    void esteIntegralist_notaNull_returneazaFalse() {
        List<Participare> participari = List.of(
                new Participare(student, materieS1, null),
                new Participare(student, materieS2, 9)
        );
        assertFalse(Main.esteStudentulIntegralist(student, participari));
    }

    @Test
    void esteIntegralist_studentNou_returneazaTrue() {
        int anulCurent = java.time.Year.now().getValue();
        Student studentNou = new Student(specializare, "Nou", "Student", null, null, anulCurent);
        assertTrue(Main.esteStudentulIntegralist(studentNou, List.of()));
    }
    @Test
    void medie_calculPonderat_corect() {
        List<Participare> participari = List.of(
                new Participare(student, materieS1, 10),
                new Participare(student, materieS2, 8)
        );
        assertEquals(82.0 / 9.0, Main.mediaNotelorStudentului(student, participari), 0.001);
    }

    @Test
    void medie_toateNotele10_returneaza10() {
        List<Participare> participari = List.of(
                new Participare(student, materieS1, 10),
                new Participare(student, materieS2, 10)
        );
        assertEquals(10.0, Main.mediaNotelorStudentului(student, participari), 0.001);
    }

    @Test
    void medie_faraParticipari_returneaza0() {
        int anulCurent = java.time.Year.now().getValue();
        Student studentNou = new Student(specializare, "Nou", "Student", null, null, anulCurent);
        assertEquals(0.0, Main.mediaNotelorStudentului(studentNou, List.of()), 0.001);
    }
}