package com.example.gestionecartelleesattoriali.service.contribuente;

import com.example.gestionecartelleesattoriali.dto.ReportContribuentiDTO;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;

import java.util.List;

public interface ContribuenteService {
    List<Contribuente> listAllElements(boolean eager);

    Contribuente caricaSingoloElemento(Long id);

    Contribuente aggiorna(Contribuente contribuenteInstance);

    Contribuente inserisciNuovo(Contribuente contribuenteInstance);

    void rimuovi(Long idToRemove);

    Boolean verificaInContenzioso(Long id);

    ReportContribuentiDTO generaReport();
}
