package com.example.gestionecartelleesattoriali.web.api;

import com.example.gestionecartelleesattoriali.dto.StoricoEvaseDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.storicoevase.StoricoEvase;
import com.example.gestionecartelleesattoriali.service.storicoevase.StoricoEvaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/storicoevase")
public class StoricoEvaseController {

    @Autowired
    private StoricoEvaseService service;

    @GetMapping("/liststorico")
    @ResponseStatus(HttpStatus.CREATED)
    public List<StoricoEvaseDTO> storicizzaCartellePrimaDi(@RequestBody LocalDate dataRiferimento){
        List<StoricoEvaseDTO> result = StoricoEvaseDTO.buildDTOListFromModelList(service.getStoricizzazione(dataRiferimento, StatoCartella.CONCLUSA));
        return result;
    }
}
