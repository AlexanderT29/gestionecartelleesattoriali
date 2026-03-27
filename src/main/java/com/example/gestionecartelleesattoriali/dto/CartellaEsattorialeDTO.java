package com.example.gestionecartelleesattoriali.dto;

import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CartellaEsattorialeDTO {

    private Long id;

    @NotBlank(message = "Devi valorizzare il campo Descrizione!")
    private String descrizione;

    @NotNull(message = "La data di creazione non può essere null!")
    private LocalDate dataCreazione;

    @NotNull(message = "L'Importo non può essere nullo!")
    private Double importo;

    @NotNull(message = "Il campo Stato non può essere nullo!")
    private StatoCartella stato;

    @NotNull(message = "Il campo Contribuente non può essere nullo!")
    private ContribuenteDTO contribuente;

    public CartellaEsattorialeDTO() {
    }

    public CartellaEsattorialeDTO(Long id, String descrizione, LocalDate dataCreazione, Double importo, StatoCartella stato, ContribuenteDTO contribuenteDTO) {
        this.id = id;
        this.descrizione = descrizione;
        this.dataCreazione = dataCreazione;
        this.importo = importo;
        this.stato = stato;
        this.contribuente = contribuenteDTO;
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

    public ContribuenteDTO getContribuente() {
        return contribuente;
    }

    public void setContribuente(ContribuenteDTO contribuenteDTO) {
        this.contribuente = contribuenteDTO;
    }

    public CartellaEsattoriale buildModel(){
        CartellaEsattoriale cartella = new CartellaEsattoriale(this.id, this.descrizione, this.dataCreazione, this.importo, this.stato, this.contribuente != null ? this.contribuente.buildModel() :  null);
        return cartella;
    }

    public static CartellaEsattorialeDTO buildDTOFromModel(CartellaEsattoriale model){
        return new CartellaEsattorialeDTO(
                model.getId(),
                model.getDescrizione(),
                model.getDataCreazione(),
                model.getImporto(),
                model.getStato(),
                model.getContribuente() != null ? ContribuenteDTO.buildDTOFromModel(model.getContribuente(), false) : null
        );
    }

    public static List<CartellaEsattorialeDTO> buildListDTOFromListModel(List<CartellaEsattoriale> modelList){
         return modelList.stream().map(cartellaEsattoriale -> {
            CartellaEsattorialeDTO result = CartellaEsattorialeDTO.buildDTOFromModel(cartellaEsattoriale);
            return result;
        }).collect(Collectors.toList());
    }
}
