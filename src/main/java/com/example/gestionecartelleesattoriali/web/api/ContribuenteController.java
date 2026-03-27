package com.example.gestionecartelleesattoriali.web.api;

import com.example.gestionecartelleesattoriali.dto.ContribuenteDTO;
import com.example.gestionecartelleesattoriali.dto.ReportContribuentiDTO;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.example.gestionecartelleesattoriali.service.contribuente.ContribuenteService;
import com.example.gestionecartelleesattoriali.web.api.exceptions.ContribuenteNotFoundException;
import com.example.gestionecartelleesattoriali.web.api.exceptions.IdNotNullException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/contribuente")
public class ContribuenteController {

    @Autowired
    private ContribuenteService service;

    @GetMapping
    public List<ContribuenteDTO> getAll() {
        return ContribuenteDTO.buildDTOListFromModelList(service.listAllElements(false), false);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContribuenteDTO createNew(@Valid @RequestBody ContribuenteDTO contribuenteInput){

        if(contribuenteInput.getId() != null){
            throw new IdNotNullException("Non è ammesso un id per la creazione di un nuovo Contribuente");
        }
        Contribuente contribuente = service.inserisciNuovo(contribuenteInput.buildModel());
        ContribuenteDTO resultDTO = ContribuenteDTO.buildDTOFromModel(contribuente, true);
        return resultDTO;
    }

    @PutMapping("/{id}")
    public ContribuenteDTO update(@Valid @RequestBody ContribuenteDTO contribuenteInput, @PathVariable(required = true) Long id) {
        Contribuente contribuente = service.caricaSingoloElemento(id);

        if (contribuente == null)
            throw new ContribuenteNotFoundException("Contribuente not found con id: " + id);

        contribuenteInput.setId(id);
        Contribuente contribuenteAggiornato = service.aggiorna(contribuenteInput.buildModel());
        return ContribuenteDTO.buildDTOFromModel(contribuenteAggiornato, false);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(required = true) Long id) {
        service.rimuovi(id);
    }

    @GetMapping("/contenzioso")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<ContribuenteDTO> verificaConteziosi(){
        List<ContribuenteDTO> contribuenti = ContribuenteDTO.buildDTOListFromModelList(service.listAllElements(false), false);
        for(ContribuenteDTO contribuente: contribuenti){
            contribuente.setDaAttenzionare(service.verificaInContenzioso(contribuente.getId()));
        }
        return contribuenti;
    }

    @GetMapping("/report")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ReportContribuentiDTO generaReport(){
        return service.generaReport();
    }

}
