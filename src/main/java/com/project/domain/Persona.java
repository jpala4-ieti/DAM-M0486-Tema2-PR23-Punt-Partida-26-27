package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * PERSONA: usuari de la xarxa de biblioteques.
 *
 * Persona N:M Exemplar, però la relació té DADES PRÒPIES (dates, si està activa) i es pot
 * repetir (la mateixa persona pot tornar a agafar el mateix exemplar). Per això NO es mapeja
 * amb @ManyToMany sinó amb l'entitat d'associació Prestec:
 *   Persona 1 ── N Prestec N ── 1 Exemplar
 * Equivalent a Employee <-> Course a través d'Enrollment a l'exemple ManyToMany.
 */
// TODO 1: @Entity i @Table (tria el nom de la taula, per exemple "persones")
public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO 2: @Id i @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personaId;

    // TODO 3: @Column amb unique = true i nullable = false
    private String dni;

    // TODO 4: @Column amb nullable = false
    private String nom;

    private String telefon;
    private String email;

    // TODO 5: Relació @OneToMany amb Prestec, costat INVERS.
    // - mappedBy = "persona"
    private Set<Prestec> prestecs = new HashSet<>();

    public Persona() {}

    public Persona(String dni, String nom, String telefon, String email) {
        this.dni = dni;
        this.nom = nom;
        this.telefon = telefon;
        this.email = email;
    }

    public Long getPersonaId() { return personaId; }
    public void setPersonaId(Long personaId) { this.personaId = personaId; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Set<Prestec> getPrestecs() { return prestecs; }
    public void setPrestecs(Set<Prestec> prestecs) { this.prestecs = prestecs; }

    // toString() sense la col·lecció 'prestecs' (LAZY i bidireccional).
    @Override
    public String toString() {
        return "Persona{id=" + personaId + ", dni='" + dni + "', nom='" + nom + "'}";
    }
}
