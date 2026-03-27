package com.example.gestionecartelleesattoriali.dto;

import jakarta.validation.constraints.NotNull;

public class ReportContribuentiDTO {


    private Double importoTotale;

    private Double conclusoPagato;

    private Double totaleContenzioso;

    public ReportContribuentiDTO() {
    }

    public ReportContribuentiDTO(Double importoTotale, Double conclusoPagato, Double totaleContenzioso) {
        this.importoTotale = importoTotale;
        this.conclusoPagato = conclusoPagato;
        this.totaleContenzioso = totaleContenzioso;
    }

    public Double getImportoTotale() {
        return importoTotale;
    }

    public void setImportoTotale(Double importoTotale) {
        this.importoTotale = importoTotale;
    }

    public Double getConclusoPagato() {
        return conclusoPagato;
    }

    public void setConclusoPagato(Double conclusoPagato) {
        this.conclusoPagato = conclusoPagato;
    }

    public Double getTotaleContenzioso() {
        return totaleContenzioso;
    }

    public void setTotaleContenzioso(Double totaleContenzioso) {
        this.totaleContenzioso = totaleContenzioso;
    }
}
