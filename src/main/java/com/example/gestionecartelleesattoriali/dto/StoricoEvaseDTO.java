package com.example.gestionecartelleesattoriali.dto;

import com.example.gestionecartelleesattoriali.model.storicoevase.StoricoEvase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class StoricoEvaseDTO {

    private Long id;

    @NotBlank(message = "L'ID della cartella originale è obbligatorio")
    private String idCartellaOld;

    @NotBlank(message = "La descrizione originale è obbligatoria")
    private String descrizioneOld;

    @NotNull(message = "L'importo originale non può essere nullo")
    private Double importoOld;

    @NotNull(message = "La data di creazione originale non può essere nulla")
    private LocalDate dataCreazioneOld;

    @NotBlank(message = "Il nome del contribuente al momento dell'evasione è obbligatorio")
    private String nomeContribuenteOld;

    @NotBlank(message = "Il cognome del contribuente al momento dell'evasione è obbligatorio")
    private String cognomeContribuenteOld;

    @NotBlank(message = "Il codice fiscale al momento dell'evasione è obbligatorio")
    private String codiceFiscaleOld;

    @NotNull(message = "La data di storicizzazione è obbligatoria")
    private LocalDate dataStoricizzazione;

    public StoricoEvaseDTO() {
    }

    public StoricoEvaseDTO(Long id, String idCartellaOld, String descrizioneOld, Double importoOld,
                           LocalDate dataCreazioneOld, String nomeContribuenteOld,
                           String cognomeContribuenteOld, String codiceFiscaleOld,
                           LocalDate dataStoricizzazione) {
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


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIdCartellaOld() { return idCartellaOld; }
    public void setIdCartellaOld(String idCartellaOld) { this.idCartellaOld = idCartellaOld; }

    public String getDescrizioneOld() { return descrizioneOld; }
    public void setDescrizioneOld(String descrizioneOld) { this.descrizioneOld = descrizioneOld; }

    public Double getImportoOld() { return importoOld; }
    public void setImportoOld(Double importoOld) { this.importoOld = importoOld; }

    public LocalDate getDataCreazioneOld() { return dataCreazioneOld; }
    public void setDataCreazioneOld(LocalDate dataCreazioneOld) { this.dataCreazioneOld = dataCreazioneOld; }

    public String getNomeContribuenteOld() { return nomeContribuenteOld; }
    public void setNomeContribuenteOld(String nomeContribuenteOld) { this.nomeContribuenteOld = nomeContribuenteOld; }

    public String getCognomeContribuenteOld() { return cognomeContribuenteOld; }
    public void setCognomeContribuenteOld(String cognomeContribuenteOld) { this.cognomeContribuenteOld = cognomeContribuenteOld; }

    public String getCodiceFiscaleOld() { return codiceFiscaleOld; }
    public void setCodiceFiscaleOld(String codiceFiscaleOld) { this.codiceFiscaleOld = codiceFiscaleOld; }

    public LocalDate getDataStoricizzazione() { return dataStoricizzazione; }
    public void setDataStoricizzazione(LocalDate dataStoricizzazione) { this.dataStoricizzazione = dataStoricizzazione; }

    public static StoricoEvaseDTO buildDTOFromModel(StoricoEvase model) {
        return new StoricoEvaseDTO(
                model.getId(),
                model.getIdCartellaOld(),
                model.getDescrizioneOld(),
                model.getImportoOld(),
                model.getDataCreazioneOld(),
                model.getNomeContribuenteOld(),
                model.getCognomeContribuenteOld(),
                model.getCodiceFiscaleOld(),
                model.getDataStoricizzazione()
        );
    }
    public StoricoEvase buildModel() {
        return new StoricoEvase(
                this.id,
                this.idCartellaOld,
                this.descrizioneOld,
                this.importoOld,
                this.dataCreazioneOld,
                this.nomeContribuenteOld,
                this.cognomeContribuenteOld,
                this.codiceFiscaleOld,
                this.dataStoricizzazione
        );
    }
    public static List<StoricoEvaseDTO> buildDTOListFromModelList(List<StoricoEvase> modelList) {
        return modelList.stream()
                .map(StoricoEvaseDTO::buildDTOFromModel)
                .collect(Collectors.toList());
    }
}