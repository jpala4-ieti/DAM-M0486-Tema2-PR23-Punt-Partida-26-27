package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * LLIBRE: l'obra intel·lectual (no la còpia física, que és Exemplar).
 *
 * - Llibre N:M Autor, amb @ManyToMany. Llibre és el costat PROPIETARI (té el @JoinTable).
 *   Equivalent a Employee a l'exemple ManyToMany (Employee <-> Project).
 * - Llibre 1:N Exemplar. Equivalent a Cart -> Item a l'exemple OneToMany.
 */
// TODO 1: @Entity i @Table (tria el nom de la taula, per exemple "llibres")
public class Llibre implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO 2: @Id i @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long llibreId;

    // TODO 3: @Column amb unique = true i nullable = false (no hi pot haver dos llibres amb el mateix ISBN)
    private String isbn;

    // TODO 4: @Column amb nullable = false
    private String titol;

    private String editorial;

    // Integer (i no int) perquè pot ser null.
    private Integer anyPublicacio;

    // TODO 5: Relació @ManyToMany amb Autor, costat PROPIETARI.
    // - @JoinTable amb el nom de la taula pont, joinColumns (FK cap a aquest llibre)
    //   i inverseJoinColumns (FK cap a l'autor).
    // - cascade = {CascadeType.PERSIST, CascadeType.MERGE}. MAI REMOVE ni ALL en un @ManyToMany:
    //   esborrar un llibre esborraria autors que comparteix amb altres llibres.
    // - Les col·leccions ja són LAZY per defecte.
    // - Set (i no List): la taula pont té clau primària composta i no admet parelles repetides.
    private Set<Autor> autors = new HashSet<>();

    // TODO 6: Relació @OneToMany amb Exemplar, costat INVERS.
    // - mappedBy = "llibre" (el nom de l'atribut d'Exemplar que té la @ManyToOne).
    private Set<Exemplar> exemplars = new HashSet<>();

    public Llibre() {}

    public Llibre(String isbn, String titol, String editorial, Integer anyPublicacio) {
        this.isbn = isbn;
        this.titol = titol;
        this.editorial = editorial;
        this.anyPublicacio = anyPublicacio;
    }

    // ═══════════════════════════════════════════════════════════════════
    // MÈTODES D'AJUDA DE LA RELACIÓ N:M
    // Mantenen sincronitzats els DOS costats de la relació en memòria.
    // Hibernate només desa el que hi ha al costat propietari (this.autors).
    // ═══════════════════════════════════════════════════════════════════

    // TODO 7: Afegir l'autor a this.autors i aquest llibre a autor.getLlibres().
    // Com que 'autors' és un Set, afegir dues vegades el mateix autor no el duplica.
    public void afegirAutor(Autor autor) {
        // TODO
    }

    // TODO 8: Treure l'autor de this.autors i aquest llibre d'autor.getLlibres().
    public void treureAutor(Autor autor) {
        // TODO
    }

    public Long getLlibreId() { return llibreId; }
    public void setLlibreId(Long llibreId) { this.llibreId = llibreId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitol() { return titol; }
    public void setTitol(String titol) { this.titol = titol; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getAnyPublicacio() { return anyPublicacio; }
    public void setAnyPublicacio(Integer anyPublicacio) { this.anyPublicacio = anyPublicacio; }
    public Set<Autor> getAutors() { return autors; }
    public void setAutors(Set<Autor> autors) { this.autors = autors; }
    public Set<Exemplar> getExemplars() { return exemplars; }
    public void setExemplars(Set<Exemplar> exemplars) { this.exemplars = exemplars; }

    // toString() sense les col·leccions (autors/exemplars): són LAZY i la relació és
    // bidireccional (LazyInitializationException o bucle infinit).
    @Override
    public String toString() {
        return "Llibre{id=" + llibreId + ", isbn='" + isbn + "', titol='" + titol + "'}";
    }
}
