package com.example.gestionecartelleesattoriali.service.storicoevase;

import com.example.gestionecartelleesattoriali.dto.ContribuenteDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.example.gestionecartelleesattoriali.model.storicoevase.StoricoEvase;

import java.time.LocalDate;
import java.util.List;

public interface StoricoEvaseService {

    List<StoricoEvase> listAllElements(boolean eager);

    StoricoEvase inserisciNuovo(StoricoEvase storicoInstance);

    List<StoricoEvase> getStoricizzazione(LocalDate date, StatoCartella stato);
}
