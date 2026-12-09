package com.project.dao;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.project.domain.Autor;
import com.project.domain.Biblioteca;
import com.project.domain.Exemplar;
import com.project.domain.Llibre;
import com.project.domain.Persona;
import com.project.domain.Prestec;

/**
 * Classe MANAGER: Patró DAO (Data Access Object)
 * Centralitza totes les operacions amb la base de dades.
 *
 * El mapeig es fa amb anotacions de JPA (jakarta.persistence) i es treballa amb l'API
 * nativa de Hibernate: SessionFactory i Session.
 *
 * CADA OPERACIÓ ES FA EN UNA SOLA TRANSACCIÓ. Hi ha dues maneres equivalents d'escriure-la:
 * - Versió EXPLÍCITA (vegeu addAutor): openSession, beginTransaction, commit / rollback.
 * - Versió CURTA: factory.fromTransaction(session -> { ... return resultat; }) o
 *   factory.inTransaction(session -> { ... }) si no retorna res. Obren la sessió, fan commit
 *   (o ROLLBACK si surt una excepció) i la tanquen.
 *
 * CRITERI D'ERRORS (el mateix que a l'exemple ManyToMany):
 * - Fer servir un id que no existeix (autor, llibre, exemplar, persona, préstec...):
 *   IllegalArgumentException.
 * - Incomplir una regla de negoci (prestar un exemplar no disponible, retornar un préstec
 *   ja retornat): IllegalStateException.
 * En tots dos casos l'excepció ha de SORTIR del mètode: la transacció fa rollback i no es
 * desa res. No s'ha de capturar dins del Manager per mostrar un missatge i retornar null:
 * qui crida (el Main, un test) ha de poder saber que l'operació s'ha rebutjat i per què.
 */
public class Manager {

    // SESSIONFACTORY: Objecte pesat que es crea UNA SOLA VEGADA.
    // Guarda el mapa classe <-> taula i la connexió, i fabrica les sessions.
    private static SessionFactory factory;

    // ═══════════════════════════════════════════════════════════════════
    // INICIALITZACIÓ DE HIBERNATE - NO CAL MODIFICAR
    // ═══════════════════════════════════════════════════════════════════

    // Configuration llegeix automàticament el fitxer hibernate.properties del classpath.
    public static void createSessionFactory() {
        factory = newConfiguration().buildSessionFactory();
    }

    // Variant per fer servir un altre fitxer de propietats (per exemple un hibernate-mysql.properties
    // a l'exercici d'ampliació). Les seves propietats s'afegeixen a les de hibernate.properties
    // i les sobreescriuen.
    public static void createSessionFactory(String propertiesFileName) {
        Properties properties = new Properties();
        try (InputStream input = Manager.class.getClassLoader().getResourceAsStream(propertiesFileName)) {
            if (input == null) {
                throw new IllegalArgumentException("No s'ha pogut trobar " + propertiesFileName);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        factory = newConfiguration().addProperties(properties).buildSessionFactory();
    }

    // Amb anotacions JPA cal indicar a Hibernate quines classes són entitats.
    // Una classe que encara no tingui @Entity no es pot desar ni consultar.
    private static Configuration newConfiguration() {
        return new Configuration()
                .addAnnotatedClass(Biblioteca.class)
                .addAnnotatedClass(Llibre.class)
                .addAnnotatedClass(Autor.class)
                .addAnnotatedClass(Exemplar.class)
                .addAnnotatedClass(Persona.class)
                .addAnnotatedClass(Prestec.class);
    }

    // Accés a la SessionFactory: útil als tests per comprovar la BBDD directament
    // (per exemple, comptar les files de la taula pont amb SQL natiu).
    public static SessionFactory getSessionFactory() {
        return factory;
    }

    public static void close() {
        if (factory != null && factory.isOpen()) factory.close();
    }

    // ═══════════════════════════════════════════════════════════════════
    // 1. PERSISTÈNCIA BÀSICA - A IMPLEMENTAR
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Crea i desa un autor nou.
     * Aquest mètode té la versió EXPLÍCITA de la transacció, perquè se'n vegin totes les peces.
     *
     * @param nom Nom complet de l'autor
     * @return L'autor desat (amb l'id que li ha assignat la BBDD)
     */
    public static Autor addAutor(String nom) {
        // TRY-WITH-RESOURCES: la Session es tanca sola en acabar el bloc.
        try (Session session = factory.openSession()) {
            // TRANSACTION: agrupa les operacions. O es fan totes o no se'n fa cap.
            Transaction tx = session.beginTransaction();
            try {
                Autor autor = null;
                // TODO: Crear l'objecte Autor amb el constructor i desar-lo amb session.persist()

                // COMMIT: aquí es confirmen els canvis a la BBDD.
                tx.commit();
                return autor;
            } catch (RuntimeException e) {
                // ROLLBACK: davant de qualsevol excepció es desfan els canvis i l'excepció surt.
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }
    }

    /**
     * Crea i desa un llibre nou (encara sense autors).
     * A partir d'aquí els mètodes fan servir la versió CURTA (fromTransaction / inTransaction).
     *
     * @param isbn Codi ISBN (únic: identifica el llibre, no l'exemplar)
     * @param titol Títol del llibre
     * @param editorial Nom de l'editorial
     * @param anyPublicacio Any de publicació (pot ser null)
     * @return El llibre desat
     */
    public static Llibre addLlibre(String isbn, String titol, String editorial, Integer anyPublicacio) {
        return factory.fromTransaction(session -> {
            Llibre llibre = null;
            // TODO: Crear l'objecte Llibre amb el constructor i desar-lo

            return llibre;
        });
    }

    /**
     * Crea i desa una biblioteca nova.
     *
     * @return La biblioteca desada
     */
    public static Biblioteca addBiblioteca(String nom, String ciutat, String adreca, String telefon, String email) {
        return factory.fromTransaction(session -> {
            Biblioteca biblioteca = null;
            // TODO: Crear l'objecte Biblioteca amb el constructor i desar-lo

            return biblioteca;
        });
    }

    /**
     * Crea i desa un exemplar (còpia física) d'un llibre en una biblioteca.
     *
     * @param codiBarres Codi de barres de l'exemplar (únic)
     * @param llibre Llibre del qual és còpia
     * @param biblioteca Biblioteca on es troba
     * @return L'exemplar desat (disponible)
     */
    public static Exemplar addExemplar(String codiBarres, Llibre llibre, Biblioteca biblioteca) {
        return factory.fromTransaction(session -> {
            Exemplar exemplar = null;
            // TODO:
            // 1. Els objectes 'llibre' i 'biblioteca' que arriben són DETACHED (la sessió que els va
            //    crear ja està tancada). Recupera'ls dins d'aquesta sessió amb
            //    session.find(Llibre.class, llibre.getLlibreId()) i el mateix per a la biblioteca.
            //    Si algun no existeix (null): IllegalArgumentException.
            // 2. Crear l'exemplar amb el constructor (ja posa disponible = true) i desar-lo.

            return exemplar;
        });
    }

    /**
     * Crea i desa una persona (usuari de la biblioteca).
     *
     * @param dni DNI (únic)
     * @return La persona desada
     */
    public static Persona addPersona(String dni, String nom, String telefon, String email) {
        return factory.fromTransaction(session -> {
            Persona persona = null;
            // TODO: Crear l'objecte Persona amb el constructor i desar-la

            return persona;
        });
    }

    // ═══════════════════════════════════════════════════════════════════
    // 2. RELACIÓ N:M (Llibre <-> Autor) - A IMPLEMENTAR
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Actualitza el nom d'un autor i el vincula amb un conjunt de llibres.
     *
     * COSTAT PROPIETARI: en una relació N:M bidireccional, Hibernate només mira el costat que
     * té el @JoinTable per escriure la taula pont. En aquest projecte és Llibre. Si només es
     * modifica autor.getLlibres() (costat invers), NO es desa res.
     *
     * Vincular dues vegades el mateix autor amb el mateix llibre no ha de crear cap fila
     * duplicada a la taula pont (ni llançar cap excepció).
     *
     * @param autorId Id de l'autor
     * @param nom Nou nom de l'autor
     * @param llibres Llibres que s'han de vincular amb l'autor (objectes detached)
     * @throws IllegalArgumentException si l'autor o algun dels llibres no existeix
     */
    public static void updateAutor(Long autorId, String nom, Set<Llibre> llibres) {
        factory.inTransaction(session -> {
            // TODO:
            // 1. Recuperar l'autor: session.find(Autor.class, autorId). Si és null: IllegalArgumentException.
            // 2. Actualitzar-ne el nom amb setNom(). No cal cridar merge ni persist: l'objecte
            //    està gestionat per la sessió i Hibernate fa l'UPDATE en el commit (dirty checking).
            // 3. Per a cada llibre del Set:
            //    a) Recuperar-lo dins d'aquesta sessió: session.find(Llibre.class, llibre.getLlibreId())
            //    b) Vincular-lo des del costat PROPIETARI amb el mètode d'ajuda: llibreDB.afegirAutor(autor)
            //    En fer commit, Hibernate insereix les files que faltin a la taula pont.
        });
    }

    // ═══════════════════════════════════════════════════════════════════
    // 3. CICLE DE VIDA DEL PRÉSTEC - A IMPLEMENTAR
    // Cada operació en UNA SOLA transacció: o es fa tot o no es fa res.
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Presta un exemplar a una persona.
     *
     * LÒGICA DE NEGOCI:
     * - Un exemplar només es pot prestar si està disponible.
     * - En prestar-lo es crea un préstec actiu i l'exemplar passa a no disponible.
     *
     * @param exemplar Exemplar a prestar (objecte detached)
     * @param persona Persona que rep el préstec (objecte detached)
     * @param dataPrestec Data d'inici del préstec
     * @param dataRetornPrevista Data prevista de retorn
     * @return El préstec creat (actiu)
     * @throws IllegalStateException si l'exemplar no està disponible (no es desa res)
     * @throws IllegalArgumentException si l'exemplar o la persona no existeixen
     */
    public static Prestec addPrestec(Exemplar exemplar, Persona persona, LocalDate dataPrestec, LocalDate dataRetornPrevista) {
        return factory.fromTransaction(session -> {
            Prestec prestec = null;
            // TODO:
            // 1. Recuperar l'exemplar ACTUAL de la BBDD: session.find(Exemplar.class, exemplar.getExemplarId()).
            //    L'objecte que arriba per paràmetre és detached i pot estar desactualitzat
            //    (potser ja s'ha prestat des que es va carregar). Recuperar també la persona.
            //    Si algun és null: IllegalArgumentException.
            // 2. Si exemplarDB.isDisponible() és false: throw new IllegalStateException(...) amb un
            //    missatge que expliqui el motiu. En sortir l'excepció, fromTransaction fa ROLLBACK.
            // 3. Crear el Prestec amb el constructor (ja posa actiu = true), amb exemplarDB i personaDB.
            // 4. exemplarDB.setDisponible(false). No cal merge: està gestionat (dirty checking).
            // 5. Desar el préstec: session.persist(prestec)

            return prestec;
        });
    }

    /**
     * Registra el retorn d'un préstec actiu.
     *
     * LÒGICA DE NEGOCI:
     * - Només es pot retornar un préstec actiu.
     * - En retornar-lo es desa la data real, el préstec deixa d'estar actiu i l'exemplar
     *   torna a estar disponible.
     *
     * @param prestecId Id del préstec
     * @param dataReal Data real de retorn (pot ser diferent de la prevista)
     * @throws IllegalStateException si el préstec ja s'havia retornat (no es desa res)
     * @throws IllegalArgumentException si el préstec no existeix
     */
    public static void registrarRetornPrestec(Long prestecId, LocalDate dataReal) {
        factory.inTransaction(session -> {
            // TODO:
            // 1. Recuperar el préstec: session.find(Prestec.class, prestecId).
            //    Si és null: IllegalArgumentException.
            // 2. Si prestec.isActiu() és false: throw new IllegalStateException(...)
            // 3. prestec.setDataRetornReal(dataReal) i prestec.setActiu(false)
            // 4. prestec.getExemplar().setDisponible(true)
            //    (dins la sessió, el proxy LAZY de l'exemplar es carrega sol en fer-lo servir)
            // No cal cridar merge: tots dos objectes estan gestionats i Hibernate fa els UPDATE en el commit.
        });
    }

    // ═══════════════════════════════════════════════════════════════════
    // 4. CONSULTES HQL - A IMPLEMENTAR
    // - Paràmetres amb nom (:nom) i setParameter("nom", valor). Mai concatenar valors a la consulta.
    // - Totes les relacions són LAZY: el que es necessiti fora de la sessió s'ha de carregar
    //   a la mateixa consulta amb JOIN FETCH, o bé retornar només les columnes que calguin.
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Retorna tots els llibres amb els seus autors ja carregats, de manera que es pugui
     * recórrer llibre.getAutors() amb la sessió tancada sense LazyInitializationException.
     *
     * PISTES:
     * - JOIN FETCH carrega la col·lecció a la mateixa consulta (i evita el problema N+1).
     * - Amb LEFT JOIN FETCH també surten els llibres que no tenen cap autor.
     *   Estructura: "SELECT l FROM Llibre l LEFT JOIN FETCH l.autors ORDER BY ..."
     * - Des de Hibernate 6 no calen DISTINCT per evitar llibres repetits en fer JOIN FETCH
     *   d'una col·lecció (posar-lo no fa cap mal).
     *
     * @return Llista de llibres (ordenats per títol) amb els autors carregats
     */
    public static List<Llibre> findLlibresAmbAutors() {
        return factory.fromSession(session -> {
            // TODO: Escriure la consulta HQL i retornar session.createQuery(hql, Llibre.class).list()
            return null;
        });
    }

    /**
     * Retorna els llibres que ara mateix estan prestats (préstecs actius) i qui els té.
     *
     * PISTES:
     * - Cal navegar Prestec -> Exemplar -> Llibre per obtenir el títol, i Prestec -> Persona
     *   per obtenir el nom.
     * - Retorna només les columnes que calen (SELECT l.titol, per.nom ...): en no retornar
     *   entitats, no hi ha cap relació LAZY que pugui fallar fora de la sessió.
     * - Filtra pels préstecs actius.
     *
     * @return Llista de Object[] on cada fila és [títol del llibre, nom de la persona]
     */
    public static List<Object[]> findLlibresEnPrestec() {
        return factory.fromSession(session -> {
            // TODO: Escriure la consulta HQL i retornar session.createQuery(hql, Object[].class).list()
            return null;
        });
    }

    /**
     * Retorna els llibres que tenen algun exemplar a la biblioteca indicada, amb els seus
     * autors ja carregats.
     *
     * PISTES:
     * - Exemplar és qui connecta Llibre amb Biblioteca: JOIN l.exemplars e ... e.biblioteca.nom
     * - Paràmetre amb nom: WHERE ... = :nom i .setParameter("nom", nomBiblioteca)
     * - Un llibre amb dos exemplars a la mateixa biblioteca només ha de sortir un cop (DISTINCT).
     * - LEFT JOIN FETCH l.autors perquè es puguin mostrar els autors fora de la sessió.
     *
     * @param nomBiblioteca Nom de la biblioteca
     * @return Llista de llibres (sense repetits, ordenats per títol) amb els autors carregats
     */
    public static List<Llibre> findLlibresDeBiblioteca(String nomBiblioteca) {
        return factory.fromSession(session -> {
            // TODO: Escriure la consulta HQL amb el paràmetre :nom
            return null;
        });
    }

    // ═══════════════════════════════════════════════════════════════════
    // MÈTODES AUXILIARS (Helpers) - NO CAL MODIFICAR
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Retorna tots els objectes d'una entitat (sense carregar-ne les relacions LAZY).
     * Els objectes retornats es poden mostrar amb toString() perquè el toString() de les
     * entitats no accedeix a cap relació.
     */
    public static <T> Collection<T> listCollection(Class<T> clazz) {
        return factory.fromSession(session ->
            session.createQuery("FROM " + clazz.getSimpleName(), clazz).list());
    }

    /**
     * Converteix una col·lecció d'objectes a String per mostrar per consola.
     */
    public static String collectionToString(Class<?> clazz, Collection<?> collection) {
        if (collection == null || collection.isEmpty()) return "   [Cap " + clazz.getSimpleName() + " trobat]";
        StringBuilder sb = new StringBuilder();
        for (Object obj : collection) sb.append("   - ").append(obj.toString()).append("\n");
        return sb.toString();
    }

    /**
     * Formata resultats de consultes que retornen Object[] (múltiples columnes).
     */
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
