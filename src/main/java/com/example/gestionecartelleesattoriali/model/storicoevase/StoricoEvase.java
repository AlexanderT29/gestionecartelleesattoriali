package com.example.gestionecartelleesattoriali.model.storicoevase;

import jakarta.persistence.*;
import org.hibernate.annotations.CollectionId;
import org.hibernate.collection.internal.StandardBagSemantics;

import java.time.LocalDate;

@Entity
@Table(name = "storicoevase")
public class StoricoEvase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "idcartellaold")
    private String idCartellaOld;
    @Column(name = "descrizioneold")
    private String descrizioneOld;
    @Column(name = "importoold")
    private Double importoOld;
    @Column(name = "datacreazioneold")
    private LocalDate dataCreazioneOld;
    @Column(name = "nomecontribuenteold")
    private String nomeContribuenteOld;
    @Column(name = "cognomecontribuenteold")
    private String cognomeContribuenteOld;
    @Column(name = "codicefiscaleold")
    private String codiceFiscaleOld;
    @Column(name = "datastoricizzazione")
    private LocalDate dataStoricizzazione;

    public StoricoEvase() {
    }

    public StoricoEvase(Long id, String idCartellaOld, String descrizioneOld, Double importoOld, LocalDate dataCreazioneOld, String nomeContribuenteOld, String cognomeContribuenteOld, String codiceFiscaleOld, LocalDate dataStoricizzazione) {
        this.id = id;
        this.idCartellaOld = idCartellaOld;
        this.descrizioneOld = descrizioneOld;
        this.importoOld = importoOld;
        this.dataCreazioneOld = dataCreazioneOld;
        this.nomeContribuenteOld = nomeContribuenteOld;
        this.cognomeContribuenteOld = cognomeContribuenteOld;
        this.codiceFiscaleOld = codiceFiscaleOld;
        this.dataStoricizzazione = dataStoricizzazione;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdCartellaOld() {
        return idCartellaOld;
    }

    public void setIdCartellaOld(String idCartellaOld) {
        this.idCartellaOld = idCartellaOld;
    }

    public String getDescrizioneOld() {
        return descrizioneOld;
    }

    public void setDescrizioneOld(String descrizioneOld) {
        this.descrizioneOld = descrizioneOld;
    }

    public Double getImportoOld() {
        return importoOld;
    }

    public void setImportoOld(Double importoOld) {
        this.importoOld = importoOld;
    }

    public LocalDate getDataCreazioneOld() {
        return dataCreazioneOld;
    }

    public void setDataCreazioneOld(LocalDate dataCreazioneOld) {
        this.dataCreazioneOld = dataCreazioneOld;
    }

    public String getNomeContribuenteOld() {
        return nomeContribuenteOld;
    }

    public void setNomeContribuenteOld(String nomeContribuenteOld) {
        this.nomeContribuenteOld = nomeContribuenteOld;
    }

    public String getCognomeContribuenteOld() {
        return cognomeContribuenteOld;
    }

    public void setCognomeContribuenteOld(String cognomeContribuenteOld) {
        this.cognomeContribuenteOld = cognomeContribuenteOld;
    }

    public String getCodiceFiscaleOld() {
        return codiceFiscaleOld;
    }

    public void setCodiceFiscaleOld(String codiceFiscaleOld) {
        this.codiceFiscaleOld = codiceFiscaleOld;
    }

    public LocalDate getDataStoricizzazione() {
        return dataStoricizzazione;
    }

    public void setDataStoricizzazione(LocalDate dataStoricizzazione) {
        this.dataStoricizzazione = dataStoricizzazione;
    }
}
