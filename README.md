# 🎓 University Scholarship Management System

Acest proiect este o aplicație Java dezvoltată pentru a automatiza procesul de evaluare a performanțelor academice și de distribuire a burselor universitare. Aplicația citește date dintr-o bază de date externă (fișiere Excel), aplică reguli complexe de business pentru a calcula mediile și statutul studenților, și generează o alocare eficientă a burselor.

Proiectul este construit punând accent pe principiile **Programării Orientate pe Obiecte (OOP)**, arhitectură curată și testare automată.

## 🚀 Funcționalități Principale

* **Procesare Date din Excel:** Integrare cu biblioteca `Apache POI` pentru citirea și maparea datelor din fișiere `.xlsx` (Materii, Specializări, Studenți, Participări, Burse) direct în obiecte Java.
* **Logică de Business Complexă:**
* Calculul automat al semestrelor relevante în funcție de anul înmatriculării.
* Determinarea statutului de student „integralist” prin filtrarea notelor din sesiunile anterioare.
* Calculul matematic precis al **mediei ponderate** pe baza creditelor alocate fiecărei materii.


* **Alocare Burse:** Algoritm de asociere a studenților eligibili cu bursele disponibile (Excelență, Merit, Studiu, Socială).
* **Testare Automată (Unit Testing):** Logica principală de calcul este securizată prin teste unitare scrise cu **JUnit 5**, care acoperă scenarii de succes și edge-case-uri (ex: împărțirea la zero, note lipsă, studenți înmatriculați recent).

## 🛠️ Tehnologii și Concepte Folosite

* **Limbaj:** Java
* **Biblioteci externe:** Apache POI (Manipulare fișiere Office), JUnit 5 (Unit Testing)
* **Concepte Arhitecturale:**
* **OOP:** Încapsulare, structuri decuplate de date (`Entities`: Student, Materie, Bursa, etc.).
* **Design Patterns:** Utilizarea modelului *Wrapper / Data Transfer Object (DTO)* prin clasa `AlgorithmInput` pentru a asambla și transfera seturile de date către metodele de calcul.
* **Java Streams API:** Folosit intensiv pentru filtrarea și procesarea eficientă a colecțiilor de date (`filter`, `map`, `reduce`).
* **Gestionarea Resurselor:** Utilizarea blocurilor `try-with-resources` pentru prevenirea pierderilor de memorie la citirea și scrierea fișierelor.



## 📂 Structura Proiectului

```text
src/
├── main/java/org/example/
│   ├── entities/          # Modelele de date (Student, Materie, Specializare, Participare, Bursa)
│   ├── AlgorithmInput     # Clasa DTO care grupează toate colecțiile de date
│   └── Main               # Punctul de intrare, algoritmii de calcul și procesarea fișierelor POI
└── test/java/             # Suita de teste unitare (JUnit) pentru validarea calculelor

```

## 🗺️ Roadmap (Planuri de dezvoltare)

* [ ] **Algoritmi avansați de sortare:** Alocarea dinamică a unui buget fix de burse pe baza unui algoritm care sortează studenții descrescător după medie.
* [ ] **Migrarea către baze de date relaționale:** Înlocuirea fișierului Excel cu o bază de date SQL și utilizarea JDBC/Hibernate pentru persistență.
* [ ] **Interfață Grafică (GUI):** Implementarea unei interfețe grafice intuitive (ex. JavaFX) pentru a permite utilizatorilor non-tehnici să opereze programul.
* [ ] **Export automat în PDF:** Generarea cataloagelor finale cu bursierii în format PDF.

## 👨‍💻 Autor

**Daniel-Dumitru Turcu** *Student la Ingineria Calculatoarelor*
