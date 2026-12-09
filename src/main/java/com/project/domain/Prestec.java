package com.project.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * PRESTEC: entitat d'ASSOCIACIÓ entre Persona i Exemplar. Registra cada préstec.
 *
 * És la "taula pont" de la relació N:M Persona <-> Exemplar convertida en entitat, perquè
 * la relació té dades pròpies (dates, actiu) i la parella (persona, exemplar) es pot repetir.
 * Té clau pròpia i dues relacions @ManyToOne: Prestec és el costat PROPIETARI de totes dues.
 * Equivalent a Enrollment a l'exemple ManyToMany.
 */
// TODO 1: @Entity i @Table (tria el nom de la taula, per exemple "prestecs")
public class Prestec implements Serializable {

    private static final long serialVersionUID = 1L;

    // TODO 2: @Id i @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prestecId;

    // TODO 3: Relació @ManyToOne amb Exemplar.
    // - fetch = FetchType.LAZY: @ManyToOne és EAGER si no s'indica res.
    // - @JoinColumn(name = "exemplar_id", nullable = false): obligatòria.
    private Exemplar exemplar;

    // TODO 4: Relació @ManyToOne amb Persona.
    // - fetch = FetchType.LAZY
    // - @JoinColumn(name = "persona_id", nullable = false): obligatòria.
    private Persona persona;

    // java.time.LocalDate: Hibernate el mapeja directament (no cal @Temporal).
    // TODO 5: @Column amb nullable = false a dataPrestec i dataRetornPrevista
    private LocalDate dataPrestec;
    private LocalDate dataRetornPrevista;

    // Nullable: no té valor fins que l'exemplar es retorna.
    private LocalDate dataRetornReal;

    // TODO 6: @Column amb nullable = false
    private boolean actiu;

    public Prestec() {}

    public Prestec(Exemplar exemplar, Persona persona, LocalDate dataPrestec, LocalDate dataRetornPrevista) {
        this.exemplar = exemplar;
        this.persona = persona;
        this.dataPrestec = dataPrestec;
        this.dataRetornPrevista = dataRetornPrevista;
        this.actiu = true; // Per defecte, en crear-se està actiu
    }

    // OPCIONAL: pots posar la regla de negoci del retorn a l'entitat, amb un mètode que validi
    // (per exemple 'retornar(LocalDate dataReal)', que llanci IllegalStateException si el
    // préstec ja no està actiu), com fa Enrollment.complete() a l'exemple ManyToMany.

    public Long getPrestecId() { return prestecId; }
    public void setPrestecId(Long prestecId) { this.prestecId = prestecId; }
    public Exemplar getExemplar() { return exemplar; }
    public void setExemplar(Exemplar exemplar) { this.exemplar = exemplar; }
    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }
    public LocalDate getDataPrestec() { return dataPrestec; }
    public void setDataPrestec(LocalDate dataPrestec) { this.dataPrestec = dataPrestec; }
    public LocalDate getDataRetornPrevista() { return dataRetornPrevista; }
    public void setDataRetornPrevista(LocalDate dataRetornPrevista) { this.dataRetornPrevista = dataRetornPrevista; }
    public LocalDate getDataRetornReal() { return dataRetornReal; }
    public void setDataRetornReal(LocalDate dataRetornReal) { this.dataRetornReal = dataRetornReal; }
    public boolean isActiu() { return actiu; }
    public void setActiu(boolean actiu) { this.actiu = actiu; }

    // toString() sense 'exemplar' ni 'persona': amb LAZY són proxies i, amb la sessió tancada,
    // persona.getNom() llançaria LazyInitializationException.
    @Override
    public String toString() {
        return "Prestec{id=" + prestecId + ", data=" + dataPrestec + ", retornPrevist=" + dataRetornPrevista
                + ", retornReal=" + (dataRetornReal == null ? "-" : dataRetornReal) + ", actiu=" + actiu + "}";
    }
}
