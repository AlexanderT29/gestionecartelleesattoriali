package com.example.gestionecartelleesattoriali.dto;

import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContribuenteDTO {

    private Long id;

    @NotBlank(message = "Il campo Nome deve essere valorizzato!")
    private String nome;

    @NotBlank(message = "Il campo Cognome deve essere valorizzato!")
    private String cognome;

    @NotNull(message = "Il campo Data di Nascita non può essere nullo!")
    private LocalDate dataDiNascita;

    @NotBlank(message = "Il campo Codice Fiscale deve essere valorizzato!")
    private String codiceFiscale;

    @NotBlank(message = "Il campo Indirizzo deve essere valorizzato!")
    private String indirizzo;

    private Boolean daAttenzionare;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Set<CartellaEsattorialeDTO> cartelle = new HashSet<>();

    public ContribuenteDTO() {
    }

    public ContribuenteDTO(Long id, String nome, String cognome, LocalDate dataDiNascita, String codiceFiscale, String indirizzo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.codiceFiscale = codiceFiscale;
        this.indirizzo = indirizzo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public Boolean getDaAttenzionare() {
        return daAttenzionare;
    }

    public void setDaAttenzionare(Boolean daAttenzionare) {
        this.daAttenzionare = daAttenzionare;
    }

    public Set<CartellaEsattorialeDTO> getCartelle() {
        return cartelle;
    }

    public void setCartelle(Set<CartellaEsattorialeDTO> cartelle) {
        this.cartelle = cartelle;
    }

    public Contribuente buildModel(){
        Contribuente contribuente = new Contribuente(this.id, this.nome, this.cognome, this.dataDiNascita, this.codiceFiscale, this.indirizzo);
        if(this.cartelle != null){
            contribuente.setCartelle(this.cartelle.stream().map(cartellaEsattorialeDTO -> {
                CartellaEsattoriale result = cartellaEsattorialeDTO.buildModel();
                return result;
            }).collect(Collectors.toSet()));
        }
        return contribuente;
    }

    public static ContribuenteDTO buildDTOFromModel(Contribuente model, boolean includeCartelle){
        ContribuenteDTO contribuente = new ContribuenteDTO(model.getId(), model.getNome(), model.getCognome(), model.getDataDiNascita(), model.getCodiceFiscale(), model.getIndirizzo());
        if(includeCartelle){
            contribuente.setCartelle(model.getCartelle().stream().map(cartellaEsattoriale -> {
                CartellaEsattorialeDTO result = CartellaEsattorialeDTO.buildDTOFromModel(cartellaEsattoriale);
                return result;
            }).collect(Collectors.toSet()));
        }
        return contribuente;
    }

    public static List<ContribuenteDTO> buildDTOListFromModelList(List<Contribuente> modelList, boolean includeCartelle){
        return modelList.stream().map(contribuente -> {
            ContribuenteDTO result = ContribuenteDTO.buildDTOFromModel(contribuente, includeCartelle);
            if(includeCartelle){
                result.setCartelle(contribuente.getCartelle().stream().map(cartellaEsattoriale -> {
                    CartellaEsattorialeDTO resultCartelle = CartellaEsattorialeDTO.buildDTOFromModel(cartellaEsattoriale);
                    return resultCartelle;
                }).collect(Collectors.toSet()));
            }
            return result;
        }).collect(Collectors.toList());
    }
}
