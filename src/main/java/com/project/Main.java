package com.project;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.project.dao.Manager;
import com.project.domain.*;

/**
 * Classe principal per provar el sistema de gestió de biblioteques.
 *
 * INSTRUCCIONS:
 * 1. Primer posa les anotacions JPA a les SIS entitats (paquet domain). Hibernate valida
 *    el model sencer en arrencar: una entitat a mitges pot fer fallar totes les fases.
 * 2. Després implementa els mètodes del Manager (paquet dao), fase a fase.
 * 3. Descomenta cada FASE progressivament per provar el que has implementat.
 * 4. No descomentis una fase fins que l'anterior funcioni correctament.
 *
 * La sortida que ha de mostrar el programa amb totes les fases descomentades
 * és al README.md del repositori.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Iniciant PR2.3 Gestió de Biblioteca...");

        // ---------------------------------------------------------
        // FASE 0: CONFIGURACIÓ INICIAL
        // Ja està implementada. Si createSessionFactory() llança una excepció,
        // el missatge indica quina entitat o quina relació està mal anotada.
        // ---------------------------------------------------------

        // Creem el directori data/ si no existeix (on es guardarà la BD SQLite)
        String basePath = System.getProperty("user.dir") + "/data/";
        File dir = new File(basePath);
        if (!dir.exists()) dir.mkdirs();

        // Inicialitzem Hibernate. Si falla aquí, revisa les anotacions de les entitats.
        Manager.createSessionFactory();

        // Variables per emmagatzemar els objectes creats i reutilitzar-los entre fases
        Autor a1 = null, a2 = null, a3 = null, a4 = null;
        Llibre l1 = null, l2 = null, l3 = null;
        Biblioteca biblio1 = null, biblio2 = null;
        Exemplar ex1 = null, ex2 = null, ex3 = null;
        Persona p1 = null, p2 = null;
        Prestec prestec1 = null, prestec2 = null;

        // ---------------------------------------------------------
        // FASE 1: CREACIÓ D'ENTITATS SIMPLES
        // Objectiu: Implementar addAutor() i addLlibre() al Manager
        // Es comprova: @Id i @GeneratedValue (la BBDD assigna l'id)
        // ---------------------------------------------------------

        /*
        System.out.println("\n=== FASE 1: Creació d'Autors i Llibres ===");

        a1 = Manager.addAutor("George Orwell");
        a2 = Manager.addAutor("J.K. Rowling");
        a3 = Manager.addAutor("Terry Pratchett");
        a4 = Manager.addAutor("Neil Gaiman");

        // Llibres encara sense autors assignats
        l1 = Manager.addLlibre("ISBN-111", "1984", "Editorial A", 1949);
        l2 = Manager.addLlibre("ISBN-222", "Harry Potter 1", "Editorial B", 1997);
        l3 = Manager.addLlibre("ISBN-333", "Good Omens", "Editorial C", 1990);

        // Comprovem que s'han creat (no són null) i que la BBDD els ha assignat un id
        boolean autorsOk = a1 != null && a2 != null && a3 != null && a4 != null && a1.getAutorId() != null;
        boolean llibresOk = l1 != null && l2 != null && l3 != null && l1.getLlibreId() != null;
        System.out.println("Autors creats: " + (autorsOk ? "OK" : "ERROR"));
        System.out.println("Llibres creats: " + (llibresOk ? "OK" : "ERROR"));
        */

        // ---------------------------------------------------------
        // FASE 2: RELACIÓ MANY-TO-MANY (Llibre <-> Autor)
        // Objectiu: Implementar Llibre.afegirAutor() i Manager.updateAutor()
        // Es comprova: @ManyToMany a Llibre (propietari, @JoinTable) i a Autor (mappedBy)
        // COMPTE: la relació només es desa si es modifica el costat propietari (Llibre)!
        // ---------------------------------------------------------

        /*
        System.out.println("\n=== FASE 2: Vinculació Autors-Llibres ===");

        if (a1 != null && l1 != null) {
            Manager.updateAutor(a1.getAutorId(), a1.getNom(), Set.of(l1));
            System.out.println("Autor '" + a1.getNom() + "' vinculat al llibre '" + l1.getTitol() + "'");
        }
        if (a2 != null && l2 != null) {
            Manager.updateAutor(a2.getAutorId(), a2.getNom(), Set.of(l2));
            System.out.println("Autor '" + a2.getNom() + "' vinculat al llibre '" + l2.getTitol() + "'");
        }

        // Un llibre amb DOS autors: aquí es veu que la relació és N:M
        if (a3 != null && a4 != null && l3 != null) {
            Manager.updateAutor(a3.getAutorId(), a3.getNom(), Set.of(l3));
            Manager.updateAutor(a4.getAutorId(), a4.getNom(), Set.of(l3));
            System.out.println("Autors '" + a3.getNom() + "' i '" + a4.getNom() + "' vinculats al llibre '" + l3.getTitol() + "'");
        }

        // Tornem a vincular el mateix autor amb el mateix llibre: no ha de fallar ni crear cap
        // fila duplicada a la taula pont. A la Fase 5, '1984' ha de continuar tenint 1 sol autor.
        if (a1 != null && l1 != null) {
            Manager.updateAutor(a1.getAutorId(), a1.getNom(), Set.of(l1));
            System.out.println("Vinculació repetida de '" + a1.getNom() + "' amb '" + l1.getTitol() + "': sense errors");
        }
        */

        // ---------------------------------------------------------
        // FASE 3: INFRAESTRUCTURA (Biblioteca, Exemplar, Persona)
        // Objectiu: Implementar addBiblioteca(), addExemplar() i addPersona()
        // Es comprova: @ManyToOne a Exemplar i @OneToMany a Biblioteca i Llibre
        // ---------------------------------------------------------

        /*
        System.out.println("\n=== FASE 3: Infraestructura i Usuaris ===");

        biblio1 = Manager.addBiblioteca("Biblioteca Central", "Barcelona", "C/ Gran 1", "930000000", "central@bib.cat");
        biblio2 = Manager.addBiblioteca("Biblioteca del Nord", "Girona", "C/ Nou 5", "972000000", "nord@bib.cat");
        System.out.println("Biblioteques creades: " + (biblio1 != null && biblio2 != null ? "OK" : "ERROR"));

        // Un Exemplar és una còpia física concreta d'un Llibre ubicada en una Biblioteca
        if (l1 != null && l2 != null && l3 != null && biblio1 != null && biblio2 != null) {
            ex1 = Manager.addExemplar("COD-1984-A", l1, biblio1);
            ex2 = Manager.addExemplar("COD-HP-A", l2, biblio1);
            ex3 = Manager.addExemplar("COD-GO-A", l3, biblio2);
        }
        System.out.println("Exemplars creats: " + (ex1 != null && ex2 != null && ex3 != null ? "OK" : "ERROR"));

        p1 = Manager.addPersona("12345678Z", "Maria User", "666777888", "maria@test.com");
        p2 = Manager.addPersona("87654321X", "Joan Lector", "666111222", "joan@test.com");
        System.out.println("Persones creades: " + (p1 != null && p2 != null ? "OK" : "ERROR"));

        System.out.println("\n>> Llistat d'Exemplars a la base de dades:");
        System.out.println(Manager.collectionToString(Exemplar.class, Manager.listCollection(Exemplar.class)));
        */

        // ---------------------------------------------------------
        // FASE 4: CICLE DE VIDA DEL PRÉSTEC
        // Objectiu: Implementar addPrestec() i registrarRetornPrestec()
        // Es comprova: Prestec amb les dues @ManyToOne i les regles de negoci
        // IMPORTANT: les operacions rebutjades han de llançar IllegalStateException
        // ---------------------------------------------------------

        /*
        System.out.println("\n=== FASE 4: Préstecs i Retorns ===");
        LocalDate avui = LocalDate.now();

        // 4.1. Préstec vàlid: l'exemplar està disponible
        System.out.println("\n-> 4.1 Maria agafa l'exemplar de '1984'...");
        if (ex1 != null && p1 != null) {
            prestec1 = Manager.addPrestec(ex1, p1, avui, avui.plusDays(15));
            System.out.println("Préstec creat: " + (prestec1 != null && prestec1.isActiu() ? "OK" : "ERROR - Revisa la implementació"));
        }

        // 4.2. Préstec invàlid: el mateix exemplar ja està prestat.
        // S'ha de rebutjar amb IllegalStateException i no s'ha de desar res.
        System.out.println("\n-> 4.2 Joan intenta agafar EL MATEIX exemplar (s'ha de rebutjar)...");
        if (ex1 != null && p2 != null) {
            try {
                Manager.addPrestec(ex1, p2, avui, avui.plusDays(15));
                System.out.println("ERROR - No s'ha llançat IllegalStateException!");
            } catch (IllegalStateException e) {
                System.out.println("Préstec rebutjat correctament. Motiu: " + e.getMessage());
            }
        }

        // 4.3. Retorn del préstec: el préstec es tanca i l'exemplar torna a estar disponible
        System.out.println("\n-> 4.3 Maria retorna l'exemplar...");
        if (prestec1 != null) {
            Manager.registrarRetornPrestec(prestec1.getPrestecId(), avui.plusDays(5));
            System.out.println("Retorn registrat.");
        }

        // 4.4. Retorn invàlid: el préstec ja s'ha retornat
        System.out.println("\n-> 4.4 S'intenta retornar el mateix préstec una altra vegada (s'ha de rebutjar)...");
        if (prestec1 != null) {
            try {
                Manager.registrarRetornPrestec(prestec1.getPrestecId(), avui.plusDays(6));
                System.out.println("ERROR - No s'ha llançat IllegalStateException!");
            } catch (IllegalStateException e) {
                System.out.println("Retorn rebutjat correctament. Motiu: " + e.getMessage());
            }
        }

        // 4.5. Un préstec que es queda actiu, perquè la consulta B de la Fase 5 tingui resultats
        System.out.println("\n-> 4.5 Joan agafa l'exemplar de 'Harry Potter 1' (es queda actiu)...");
        if (ex2 != null && p2 != null) {
            prestec2 = Manager.addPrestec(ex2, p2, avui, avui.plusDays(15));
            System.out.println("Préstec creat: " + (prestec2 != null && prestec2.isActiu() ? "OK" : "ERROR - Revisa la implementació"));
        }

        // Estat final: 2 préstecs (el rebutjat no s'ha desat), un de retornat i un d'actiu.
        // L'exemplar de '1984' torna a estar disponible; el de 'Harry Potter 1', no.
        System.out.println("\n>> Estat final dels Préstecs:");
        System.out.println(Manager.collectionToString(Prestec.class, Manager.listCollection(Prestec.class)));
        System.out.println(">> Estat final dels Exemplars:");
        System.out.println(Manager.collectionToString(Exemplar.class, Manager.listCollection(Exemplar.class)));
        */

        // ---------------------------------------------------------
        // FASE 5: CONSULTES HQL
        // Objectiu: Implementar les 3 consultes al Manager
        // Prerequisit: Totes les fases anteriors completades
        // Les llistes es fan servir amb la sessió ja tancada: si surt una
        // LazyInitializationException, falta un JOIN FETCH a la consulta.
        // ---------------------------------------------------------

        /*
        System.out.println("\n=== FASE 5: Consultes HQL ===");

        // Consulta A: tots els llibres amb els seus autors (JOIN FETCH)
        System.out.println("\n--- A) Llibres amb Autors ---");
        System.out.print(llibresAmbAutorsToString(Manager.findLlibresAmbAutors()));

        // Consulta B: llibres actualment prestats (préstecs actius) i qui els té
        System.out.println("\n--- B) Llibres actualment en préstec ---");
        System.out.print(Manager.formatMultipleResult(Manager.findLlibresEnPrestec()));

        // Consulta C: llibres d'una biblioteca (paràmetre amb nom)
        System.out.println("\n--- C) Llibres de la 'Biblioteca Central' ---");
        System.out.print(llibresAmbAutorsToString(Manager.findLlibresDeBiblioteca("Biblioteca Central")));

        System.out.println("\n--- C) Llibres de la 'Biblioteca del Nord' ---");
        System.out.print(llibresAmbAutorsToString(Manager.findLlibresDeBiblioteca("Biblioteca del Nord")));
        */

        // ---------------------------------------------------------
        // TANCAMENT
        // Sempre tanquem la SessionFactory al finalitzar
        // ---------------------------------------------------------
        Manager.close();
        System.out.println("\nPrograma finalitzat.");
    }

    // Mostra cada llibre amb els noms dels seus autors (ordenats alfabèticament).
    // Recorre llibre.getAutors() FORA de la sessió: només funciona si la consulta
    // els ha carregat amb JOIN FETCH.
    private static String llibresAmbAutorsToString(List<Llibre> llibres) {
        if (llibres == null || llibres.isEmpty()) return "   [Cap resultat o mètode no implementat]\n";
        StringBuilder sb = new StringBuilder();
        for (Llibre llibre : llibres) {
            Set<String> noms = new TreeSet<>();
            for (Autor autor : llibre.getAutors()) noms.add(autor.getNom());
            sb.append("   - ").append(llibre.getTitol())
              .append(" (").append(noms.size()).append(" autor/s): ")
              .append(String.join(", ", noms)).append("\n");
        }
        return sb.toString();
    }
}
