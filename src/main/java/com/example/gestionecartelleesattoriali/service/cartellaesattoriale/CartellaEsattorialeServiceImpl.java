package com.example.gestionecartelleesattoriali.service.cartellaesattoriale;

import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.repository.cartellaesattoriale.CartellaEsattorialeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartellaEsattorialeServiceImpl implements CartellaEsattorialeService{

    @Autowired
    private CartellaEsattorialeRepository repository;

    @Override
    public List<CartellaEsattoriale> listAllElements(boolean eager) {
        return (List<CartellaEsattoriale>) repository.findAll();
    }

    @Override
    public CartellaEsattoriale caricaSingoloElemento(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public CartellaEsattoriale inserisciNuovo(CartellaEsattoriale cartellaInstance) {
        return repository.save(cartellaInstance);
    }

    @Override
    public CartellaEsattoriale aggiorna(CartellaEsattoriale cartellaInstance) {
        return repository.save(cartellaInstance);
    }

    @Override
    public void rimuovi(Long idToRemove) {
        repository.deleteById(idToRemove);
    }
}
