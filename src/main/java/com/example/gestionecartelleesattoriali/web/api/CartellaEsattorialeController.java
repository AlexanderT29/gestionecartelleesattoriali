package com.example.gestionecartelleesattoriali.web.api;

import com.example.gestionecartelleesattoriali.dto.CartellaEsattorialeDTO;
import com.example.gestionecartelleesattoriali.dto.ContribuenteDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.example.gestionecartelleesattoriali.service.cartellaesattoriale.CartellaEsattorialeService;
import com.example.gestionecartelleesattoriali.web.api.exceptions.ContribuenteNotFoundException;
import com.example.gestionecartelleesattoriali.web.api.exceptions.IdNotNullException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cartellaesattoriale")
public class CartellaEsattorialeController {

    @Autowired
    private CartellaEsattorialeService service;

    @GetMapping
    public List<CartellaEsattorialeDTO> getAll() {
        return CartellaEsattorialeDTO.buildListDTOFromListModel(service.listAllElements(false));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartellaEsattorialeDTO createNew(@Valid @RequestBody CartellaEsattorialeDTO cartellaInput){

        if(cartellaInput.getId() != null){
            throw new IdNotNullException("Non è ammesso un id per la creazione di un nuovo Cartella Esattoriale");
        }
        CartellaEsattoriale cartella = service.inserisciNuovo(cartellaInput.buildModel());
        CartellaEsattorialeDTO resultDTO = CartellaEsattorialeDTO.buildDTOFromModel(cartella);
        return resultDTO;
    }

    @PutMapping("/{id}")
    public CartellaEsattorialeDTO update(@Valid @RequestBody CartellaEsattorialeDTO cartellaInput, @PathVariable(required = true) Long id) {
        CartellaEsattoriale cartella = service.caricaSingoloElemento(id);

        if (cartella == null)
            throw new ContribuenteNotFoundException("Cartella not found con id: " + id);

        cartellaInput.setId(id);
        CartellaEsattoriale cartellaAggiornata = service.aggiorna(cartellaInput.buildModel());
        return CartellaEsattorialeDTO.buildDTOFromModel(cartellaAggiornata);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(required = true) Long id) {
        service.rimuovi(id);
    }
}
