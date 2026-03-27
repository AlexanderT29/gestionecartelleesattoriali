package com.example.gestionecartelleesattoriali.service.cartellaesattoriale;

import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;

import java.util.List;

public interface CartellaEsattorialeService {

    List<CartellaEsattoriale> listAllElements(boolean eager);

    CartellaEsattoriale caricaSingoloElemento(Long id);

    CartellaEsattoriale aggiorna(CartellaEsattoriale cartellaInstance);

    CartellaEsattoriale inserisciNuovo(CartellaEsattoriale cartellaInstance);

    void rimuovi(Long idToRemove);
}
