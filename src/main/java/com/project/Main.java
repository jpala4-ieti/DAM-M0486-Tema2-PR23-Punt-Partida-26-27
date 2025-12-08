package com.project;

import java.io.File;
import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.project.dao.Manager;
import com.project.domain.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("Iniciant PR2.3 Gestió de Biblioteca...");

        // ---------------------------------------------------------
        // FASE 0: CONFIGURACIÓ INICIAL
        // ---------------------------------------------------------
        String basePath = System.getProperty("user.dir") + "/data/";
        File dir = new File(basePath);
        if (!dir.exists()) dir.mkdirs();

        // Inicialitzem Hibernate (Això ha de funcionar d'inici si el hibernate.properties és correcte)
        Manager.createSessionFactory();

        // Variables globals per a les proves (s'inicialitzaran en descomentar les fases)
        Autor a1 = null, a2 = null;
        Llibre l1 = null, l2 = null;
        Biblioteca biblio = null;
        Exemplar ex1 = null, ex2 = null;
        Persona p1 = null;
        Prestec prestec1 = null;

        // ---------------------------------------------------------
        // FASE 1: CREACIÓ D'ENTITATS SIMPLES
        // Objectiu: Implementar addAutor i addLlibre al Manager
        // ---------------------------------------------------------
        
        /*
        System.out.println("\n=== FASE 1: Creació d'Autors i Llibres ===");
        
        a1 = Manager.addAutor("George Orwell");
        a2 = Manager.addAutor("J.K. Rowling");
        
        l1 = Manager.addLlibre("ISBN-111", "1984", "Editorial A", 1949);
        l2 = Manager.addLlibre("ISBN-222", "Harry Potter 1", "Editorial B", 1997);
        
        System.out.println("Autors creats: " + (a1 != null && a2 != null ? "OK" : "ERROR"));
        System.out.println("Llibres creats: " + (l1 != null && l2 != null ? "OK" : "ERROR"));
        */

        // ---------------------------------------------------------
        // FASE 2: RELACIONS MANY-TO-MANY
        // Objectiu: Implementar updateAutor al Manager (Compte amb el costat propietari!)
        // ---------------------------------------------------------
        
        /*
        System.out.println("\n=== FASE 2: Vinculació Autors-Llibres ===");
        if (a1 != null && l1 != null) {
            Set<Llibre> setL1 = new HashSet<>(); 
            setL1.add(l1);
            Manager.updateAutor(a1.getAutorId(), a1.getNom(), setL1);
            System.out.println("Autor 1 vinculat.");
        }
        
        if (a2 != null && l2 != null) {
            Set<Llibre> setL2 = new HashSet<>(); 
            setL2.add(l2);
            Manager.updateAutor(a2.getAutorId(), a2.getNom(), setL2);
            System.out.println("Autor 2 vinculat.");
        }
        */

        // ---------------------------------------------------------
        // FASE 3: INFRAESTRUCTURA (BIBLIOTECA, EXEMPLAR, PERSONA)
        // Objectiu: Implementar addBiblioteca, addExemplar, addPersona
        // ---------------------------------------------------------
        
        /*
        System.out.println("\n=== FASE 3: Infraestructura i Usuaris ===");
        
        biblio = Manager.addBiblioteca("Biblioteca Central", "Barcelona", "C/ Gran 1", "930000000", "info@bib.cat");
        
        if (l1 != null && biblio != null) {
            ex1 = Manager.addExemplar("COD-1984-A", l1, biblio);
        }
        if (l2 != null && biblio != null) {
            ex2 = Manager.addExemplar("COD-HP-A", l2, biblio);
        }
        
        p1 = Manager.addPersona("12345678Z", "Maria User", "666777888", "maria@test.com");
        
        // Verificació: Llistem exemplars
        System.out.println(">> Llistat d'Exemplars disponibles:");
        System.out.println(Manager.collectionToString(Exemplar.class, Manager.listCollection(Exemplar.class)));
        */

        // ---------------------------------------------------------
        // FASE 4: LÒGICA DE PRÉSTECS
        // Objectiu: Implementar addPrestec (amb comprovació disponibilitat) i registrarRetornPrestec
        // ---------------------------------------------------------
        
        /*
        System.out.println("\n=== FASE 4: Préstecs i Retorns ===");
        LocalDate avui = LocalDate.now();

        // 4.1. Préstec correcte
        System.out.println("-> Intentant prestar exemplar '1984'...");
        if (ex1 != null && p1 != null) {
            prestec1 = Manager.addPrestec(ex1, p1, avui, avui.plusDays(15));
        }

        // 4.2. Préstec incorrecte (Exemplar ja prestat)
        System.out.println("-> Intentant prestar EL MATEIX exemplar (ha de fallar)...");
        Manager.addPrestec(ex1, p1, avui, avui.plusDays(15));

        // 4.3. Retorn
        System.out.println("-> Retornant el préstec...");
        if (prestec1 != null) {
            Manager.registrarRetornPrestec(prestec1.getPrestecId(), avui.plusDays(5));
        }
        
        // Verificació final d'estat
        System.out.println(">> Estat final dels Préstecs:");
        System.out.println(Manager.collectionToString(Prestec.class, Manager.listCollection(Prestec.class)));
        */

        // ---------------------------------------------------------
        // FASE 5: CONSULTES HQL
        // Objectiu: Implementar les 3 consultes al Manager
        // ---------------------------------------------------------
        
        /*
        System.out.println("\n=== FASE 5: Consultes Específiques ===");
        
        System.out.println("--- A) Llibres amb Autors (JOIN FETCH / DISTINCT) ---");
        List<Llibre> llibresAutors = Manager.findLlibresAmbAutors();
        if(llibresAutors != null) {
            for(Llibre l : llibresAutors) {
                System.out.println("   - " + l.getTitol() + " (" + l.getAutors().size() + " autors)");
            }
        }

        System.out.println("\n--- B) Llibres actualment en préstec ---");
        // Nota: Per veure resultats aquí, hauries de comentar la part del 'Retorn' a la Fase 4
        List<Object[]> enPrestec = Manager.findLlibresEnPrestec();
        System.out.println(Manager.formatMultipleResult(enPrestec));

        System.out.println("\n--- C) Llibres i les seves Biblioteques ---");
        List<Object[]> llibresBiblio = Manager.findLlibresAmbBiblioteques();
        System.out.println(Manager.formatMultipleResult(llibresBiblio));
        */

        // ---------------------------------------------------------
        // TANCAMENT
        // ---------------------------------------------------------
        Manager.close();
        System.out.println("\nPrograma finalitzat.");
    }
}