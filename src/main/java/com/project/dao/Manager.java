package com.project.dao;

import com.project.domain.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Properties;
import java.util.Set;

public class Manager {

    private static SessionFactory factory;

    public static void createSessionFactory() {
        // (Codi de configuració estàndard que ja tenies, no cal tocar-lo)
        try {
            Configuration configuration = new Configuration();
            Properties properties = new Properties();
            try (InputStream input = Manager.class.getClassLoader().getResourceAsStream("hibernate.properties")) {
                if (input == null) throw new IOException("No s'ha trobat hibernate.properties");
                properties.load(input);
                configuration.addProperties(properties);
            }
            configuration.addAnnotatedClass(Biblioteca.class);
            configuration.addAnnotatedClass(Llibre.class);
            configuration.addAnnotatedClass(Autor.class);
            configuration.addAnnotatedClass(Exemplar.class);
            configuration.addAnnotatedClass(Persona.class);
            configuration.addAnnotatedClass(Prestec.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();
            factory = configuration.buildSessionFactory(serviceRegistry);
        } catch (Throwable ex) {
            System.err.println("Error inicialitzant Hibernate: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static void close() {
        if (factory != null) factory.close();
    }

    // =================================================================================
    // MÈTODES A IMPLEMENTAR PER L'ALUMNE
    // =================================================================================

    public static Autor addAutor(String nom) {
        Session session = factory.openSession();
        Transaction tx = null;
        Autor autor = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear l'objecte Autor i persistir-lo
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return autor;
    }

    public static Llibre addLlibre(String isbn, String titol, String editorial, int anyPublicacio) {
        Session session = factory.openSession();
        Transaction tx = null;
        Llibre llibre = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear l'objecte Llibre i persistir-lo
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return llibre;
    }

    public static void updateAutor(Long autorId, String nom, Set<Llibre> llibres) {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            // TODO IMPORTANT: Relació Many-to-Many
            // 1. Recuperar l'autor per ID.
            // 2. Si l'autor existeix, actualitzar el nom.
            // 3. PISTA CRÍTICA: En JPA, per actualitzar una relació M:N, s'ha de modificar
            //    el costat "Propietari" (Owner) de la relació.
            //    Mira a les entitats qui té el @JoinTable. És Llibre.
            //    Per tant, hauràs de recórrer la llista de llibres, recuperar-los de la sessió
            //    i afegir l'autor a la seva col·lecció 'autors'.
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static Biblioteca addBiblioteca(String nom, String ciutat, String adreca, String telefon, String email) {
        Session session = factory.openSession();
        Transaction tx = null;
        Biblioteca biblio = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear i persistir Biblioteca
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return biblio;
    }

    public static Exemplar addExemplar(String codiBarres, Llibre llibre, Biblioteca bib) {
        Session session = factory.openSession();
        Transaction tx = null;
        Exemplar exemplar = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear exemplar (disponible=true), assignar relacions i persistir
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return exemplar;
    }

    public static Persona addPersona(String dni, String nom, String telefon, String email) {
        Session session = factory.openSession();
        Transaction tx = null;
        Persona persona = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear i persistir Persona
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return persona;
    }

    public static Prestec addPrestec(Exemplar ex, Persona p, LocalDate inici, LocalDate finalPrevist) {
        Session session = factory.openSession();
        Transaction tx = null;
        Prestec prestec = null;
        try {
            tx = session.beginTransaction();
            // TODO: Lògica de Préstec
            // 1. Recuperar l'exemplar de la base de dades (per tenir l'estat actualitzat).
            // 2. Comprovar si està disponible.
            // 3. SI ho està: 
            //    - Crear el Préstec (actiu=true).
            //    - Marcar l'exemplar com disponible=false.
            //    - Guardar tots els canvis (session.persist / session.merge).
            // 4. SI NO ho està: Informar per consola.
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return prestec;
    }

    public static void registrarRetornPrestec(Long prestecId, LocalDate dataReal) {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            // TODO: Lògica de Retorn
            // 1. Recuperar el préstec per ID.
            // 2. Comprovar que existeix i està actiu.
            // 3. Actualitzar dades: dataRetornReal = dataReal, actiu = false.
            // 4. Recuperar l'exemplar associat i posar disponible = true.
            // 5. Guardar canvis.
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // --- Consultes ---

    public static List<Llibre> findLlibresAmbAutors() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL amb JOIN FETCH.
            // PISTA: Si un llibre té 2 autors, el JOIN retornarà 2 files. 
            // Necessites utilitzar la paraula clau 'DISTINCT' al HQL per evitar objectes Llibre duplicats.
            return null;
        }
    }

    public static List<Object[]> findLlibresEnPrestec() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL que retorni [Títol Llibre, Nom Persona] només dels préstecs ACTIUS.
            return null;
        }
    }

    public static List<Object[]> findLlibresAmbBiblioteques() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL que retorni [Títol Llibre, Nom Biblioteca] des de l'entitat Exemplar.
            return null;
        }
    }

    // --- Helpers (No cal modificar) ---
    public static <T> Collection<T> listCollection(Class<T> clazz) {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM " + clazz.getSimpleName(), clazz).list();
        }
    }

    public static String collectionToString(Class<?> clazz, Collection<?> collection) {
        if (collection == null || collection.isEmpty()) return "   [Cap " + clazz.getSimpleName() + " trobat]";
        StringBuilder sb = new StringBuilder();
        for (Object obj : collection) sb.append("   - ").append(obj.toString()).append("\n");
        return sb.toString();
    }

    public static String formatMultipleResult(List<Object[]> results) {
        if (results == null || results.isEmpty()) return "   [Sense resultats]";
        StringBuilder sb = new StringBuilder();
        for (Object[] row : results) {
            sb.append("   - ");
            for (int i = 0; i < row.length; i++) {
                sb.append(row[i]);
                if (i < row.length - 1) sb.append(" | ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}