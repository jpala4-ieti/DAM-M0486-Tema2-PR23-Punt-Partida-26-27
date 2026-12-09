package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * EXEMPLAR: una còpia física concreta d'un llibre, ubicada en una biblioteca.
 *
 * - Exemplar N:1 Llibre i Exemplar N:1 Biblioteca: Exemplar és el costat PROPIETARI
 *   de totes dues relacions (la seva taula té les dues claus foranes).
 * - Exemplar 1:N Prestec: l'historial de préstecs de l'exemplar.
 */
// TODO 1: @Entity i @Table (tria el nom de la taula, per exemple "exemplars")
public class Exemplar implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO 2: @Id i @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exemplarId;

    // TODO 3: @Column amb unique = true i nullable = false
    private String codiBarres;

    // TODO 4: @Column amb nullable = false
    private boolean disponible;

    // TODO 5: Relació @ManyToOne amb Llibre.
    // - fetch = FetchType.LAZY: @ManyToOne és EAGER si no s'indica res.
    // - @JoinColumn(name = "llibre_id", nullable = false): un exemplar sempre és d'un llibre.
    private Llibre llibre;

    // TODO 6: Relació @ManyToOne amb Biblioteca.
    // - fetch = FetchType.LAZY
    // - @JoinColumn(name = "biblioteca_id", nullable = false)
    private Biblioteca biblioteca;

    // TODO 7: Relació @OneToMany amb Prestec (historial), costat INVERS.
    // - mappedBy = "exemplar"
    private Set<Prestec> historialPrestecs = new HashSet<>();

    public Exemplar() {}

    // NOTA: el constructor només omple el costat propietari (llibre i biblioteca), que és el
    // que Hibernate desa. No afegeix l'exemplar a llibre.getExemplars() ni a
    // biblioteca.getExemplars(): si necessites aquestes col·leccions actualitzades dins la
    // mateixa sessió, afegeix-hi mètodes d'ajuda com els de Cart/Item a l'exemple OneToMany.
    public Exemplar(String codiBarres, Llibre llibre, Biblioteca biblioteca) {
        this.codiBarres = codiBarres;
        this.llibre = llibre;
        this.biblioteca = biblioteca;
        this.disponible = true; // Per defecte disponible
    }

    public Long getExemplarId() { return exemplarId; }
    public void setExemplarId(Long exemplarId) { this.exemplarId = exemplarId; }
    public String getCodiBarres() { return codiBarres; }
    public void setCodiBarres(String codiBarres) { this.codiBarres = codiBarres; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public Llibre getLlibre() { return llibre; }
    public void setLlibre(Llibre llibre) { this.llibre = llibre; }
    public Biblioteca getBiblioteca() { return biblioteca; }
    public void setBiblioteca(Biblioteca biblioteca) { this.biblioteca = biblioteca; }
    public Set<Prestec> getHistorialPrestecs() { return historialPrestecs; }
    public void setHistorialPrestecs(Set<Prestec> historialPrestecs) { this.historialPrestecs = historialPrestecs; }

    // toString() sense 'llibre' ni 'biblioteca': amb LAZY són proxies i, amb la sessió tancada,
    // llibre.getTitol() llançaria LazyInitializationException. Per mostrar el títol, fes una
    // consulta amb JOIN FETCH (Fase 5 del Main).
    @Override
    public String toString() {
        return "Exemplar{id=" + exemplarId + ", codi='" + codiBarres + "', disponible=" + disponible + "}";
    }
}
