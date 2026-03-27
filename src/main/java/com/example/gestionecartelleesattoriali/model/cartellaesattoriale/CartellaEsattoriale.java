package com.example.gestionecartelleesattoriali.model.cartellaesattoriale;

import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cartellaesattoriale")
public class CartellaEsattoriale {

    @Id
    @GeneratedValue
    private Long id;
    @Column(name = "descrizione")
    private String descrizione;
    @Column(name = "datacreazione")
    private LocalDate dataCreazione;
    @Column(name = "importo")
    private Double importo;
    @Column(name = "stato")
    private StatoCartella stato = StatoCartella.CREATA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contribuente_id", nullable = false)
    private Contribuente contribuente;

    public CartellaEsattoriale() {
    }

    public CartellaEsattoriale(Long id, String descrizione, LocalDate dataCreazione, Double importo, StatoCartella stato, Contribuente contribuente) {
        this.id = id;
        this.descrizione = descrizione;
        this.dataCreazione = dataCreazione;
        this.importo = importo;
        this.stato = stato;
        this.contribuente = contribuente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDate getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDate dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public Double getImporto() {
        return importo;
    }

    public void setImporto(Double importo) {
        this.importo = importo;
    }

    public StatoCartella getStato() {
        return stato;
    }

    public void setStato(StatoCartella stato) {
        this.stato = stato;
    }

    public Contribuente getContribuente() {
        return contribuente;
    }

    public void setContribuente(Contribuente contribuente) {
        this.contribuente = contribuente;
    }
}
