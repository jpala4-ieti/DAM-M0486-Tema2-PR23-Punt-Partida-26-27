package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

// TODO: @Entity
public class Exemplar implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO: @Id
    private Long exemplarId;

    // TODO: @Column(unique = true)
    private String codiBarres;
    
    private boolean disponible;

    // TODO: @ManyToOne
    // TODO: @JoinColumn(name = "llibre_id")
    private Llibre llibre;

    // TODO: @ManyToOne
    // TODO: @JoinColumn(name = "biblioteca_id")
    private Biblioteca biblioteca;

    // TODO: @OneToMany(mappedBy = "exemplar")
    private Set<Prestec> historialPrestecs = new HashSet<>();

    public Exemplar() {
    }

    public Exemplar(String codiBarres, Llibre llibre, Biblioteca biblioteca) {
        this.codiBarres = codiBarres;
        this.llibre = llibre;
        this.biblioteca = biblioteca;
        this.disponible = true; // Per defecte un nou exemplar està disponible
    }

    // Getters i Setters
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

    @Override
    public String toString() {
        // Podem accedir a llibre.getTitol() de forma segura si llibre no és null
        String titolLlibre = (llibre != null) ? llibre.getTitol() : "Desconegut";
        return "Exemplar{id=" + exemplarId + ", codi='" + codiBarres + "', llibre='" + titolLlibre + "', disponible=" + disponible + "}";
    }
}