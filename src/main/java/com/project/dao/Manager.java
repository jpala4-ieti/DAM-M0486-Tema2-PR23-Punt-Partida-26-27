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

    // =================================================================================
    // 1. CONFIGURACIÓ DE HIBERNATE
    // =================================================================================

public static void createSessionFactory() {
        try {
            Configuration configuration = new Configuration();

            // En lloc de configuration.configure(), carreguem les propietats manualment
            Properties properties = new Properties();
            
            // Busquem el fitxer al classpath (dins de src/main/resources)
            try (InputStream input = Manager.class.getClassLoader().getResourceAsStream("hibernate.properties")) {
                if (input == null) {
                    throw new IOException("No s'ha trobat el fitxer 'hibernate.properties' al directori resources.");
                }
                properties.load(input);
                configuration.addProperties(properties);
                System.out.println("Fitxer hibernate.properties carregat correctament.");
            } catch (IOException e) {
                System.err.println("Error carregant hibernate.properties: " + e.getMessage());
                throw new RuntimeException(e);
            }

            // Registre de les classes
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
        if (factory != null) {
            factory.close();
        }
    }

    // =================================================================================
    // 2. MÈTODES CRUD (A IMPLEMENTAR PER L'ALUMNE)
    // =================================================================================

    public static Autor addAutor(String nom) {
        Session session = factory.openSession();
        Transaction tx = null;
        Autor autor = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear l'objecte Autor, assignar nom i guardar-lo (session.persist)
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return autor; // Retornar l'objecte creat
    }

    public static Llibre addLlibre(String isbn, String titol, String editorial, int anyPublicacio) {
        Session session = factory.openSession();
        Transaction tx = null;
        Llibre llibre = null;
        try {
            tx = session.beginTransaction();
            // TODO: Crear l'objecte Llibre i guardar-lo
            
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
            // TODO: 
            // 1. Recuperar l'autor per ID (session.get)
            // 2. Assignar la llista de llibres (compte amb la relació bidireccional si n'hi ha)
            // 3. Actualitzar (session.merge o commit automàtic en estar managed)
            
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
            // TODO: Crear i guardar la biblioteca
            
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
            // TODO: Crear l'exemplar, assignar llibre i biblioteca, i posar disponible=true
            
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
            // TODO: Crear i guardar la persona
            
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
            // TODO:
            // 1. Comprovar si l'exemplar està disponible (re-attach si cal)
            // 2. Si ho està, crear Préstec, assignar dates i posar actiu = true
            // 3. Marcar l'exemplar com disponible = false
            // 4. Guardar
            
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
            // TODO:
            // 1. Recuperar el préstec
            // 2. Assignar data real, posar actiu = false
            // 3. Recuperar l'exemplar i posar disponible = true
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // =================================================================================
    // 3. CONSULTES ESPECÍFIQUES (HQL/JPQL)
    // =================================================================================

    public static List<Llibre> findLlibresAmbAutors() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL "FROM Llibre l JOIN FETCH l.autors" (per evitar Lazy Init)
            return null;
        }
    }

    public static List<Object[]> findLlibresEnPrestec() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL que retorni títol llibre i nom persona dels préstecs actius
            return null;
        }
    }

    public static List<Object[]> findLlibresAmbBiblioteques() {
        try (Session session = factory.openSession()) {
            // TODO: Query HQL que retorni títol llibre i nom biblioteca
            return null;
        }
    }

    // =================================================================================
    // 4. HELPER METHODS (JA IMPLEMENTATS PER FACILITAR EL MAIN)
    // =================================================================================

    /**
     * Mètode genèric per llistar tots els objectes d'una classe.
     * Necessari per les comprovacions del Main.
     */
    public static <T> Collection<T> listCollection(Class<T> clazz) {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM " + clazz.getSimpleName(), clazz).list();
        } catch (Exception e) {
            System.err.println("Error llistant " + clazz.getSimpleName() + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Mètode per formatar una col·lecció a String.
     * Utilitza el toString() de l'entitat.
     */
    public static String collectionToString(Class<?> clazz, Collection<?> collection) {
        if (collection == null || collection.isEmpty()) {
            return "   [Cap " + clazz.getSimpleName() + " trobat]";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : collection) {
            sb.append("   - ").append(obj.toString()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Mètode per formatar resultats de consultes complexes (Arrays d'objectes)
     */
    public static String formatMultipleResult(List<Object[]> results) {
        if (results == null || results.isEmpty()) {
            return "   [Sense resultats]";
        }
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