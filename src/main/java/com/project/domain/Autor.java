package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * AUTOR d'un o més llibres.
 *
 * Relació N:M amb Llibre SENSE dades pròpies: es mapeja amb @ManyToMany i una taula pont.
 * Autor és el costat INVERS (mappedBy); el costat propietari és Llibre.
 * Equivalent a Project a l'exemple ManyToMany (Employee <-> Project).
 */
// TODO 1: @Entity i @Table (tria el nom de la taula, per exemple "autors")
public class Autor implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO 2: @Id i @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long autorId;

    // TODO 3: @Column amb nullable = false
    private String nom;

    // TODO 4: Relació @ManyToMany, costat INVERS.
    // - mappedBy = "autors" (el nom de l'atribut de Llibre que té el @JoinTable).
    // - Sense @JoinTable i sense cascade: la taula pont la gestiona Llibre.
    // - Les col·leccions ja són LAZY per defecte.
    // COMPTE: afegir un llibre NOMÉS aquí (autor.getLlibres().add(llibre)) NO es desa a la BBDD.
    private Set<Llibre> llibres = new HashSet<>();

    public Autor() {}

    public Autor(String nom) {
        this.nom = nom;
    }

    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Set<Llibre> getLlibres() { return llibres; }
    public void setLlibres(Set<Llibre> llibres) { this.llibres = llibres; }

    // toString() sense la col·lecció 'llibres': és LAZY (LazyInitializationException amb la
    // sessió tancada) i, com que la relació és bidireccional, provocaria un bucle infinit.
    @Override
    public String toString() {
        return "Autor{id=" + autorId + ", nom='" + nom + "'}";
    }
}
