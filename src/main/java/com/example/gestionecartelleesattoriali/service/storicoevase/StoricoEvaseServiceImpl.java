package com.example.gestionecartelleesattoriali.service.storicoevase;

import com.example.gestionecartelleesattoriali.dto.ContribuenteDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.storicoevase.StoricoEvase;
import com.example.gestionecartelleesattoriali.repository.cartellaesattoriale.CartellaEsattorialeRepository;
import com.example.gestionecartelleesattoriali.repository.storicoevase.StoricoEvaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoricoEvaseServiceImpl implements StoricoEvaseService{

    @Autowired
    private StoricoEvaseRepository repository;

    @Autowired
    private CartellaEsattorialeRepository cartellaEsattorialeRepository;

    @Override
    public List<StoricoEvase> listAllElements(boolean eager) {
        return repository.findAll();
    }

    @Override
    public StoricoEvase inserisciNuovo(StoricoEvase storicoInstance) {
        return repository.save(storicoInstance);
    }

    @Override
    public List<StoricoEvase> getStoricizzazione(LocalDate date, StatoCartella stato) {
        List<CartellaEsattoriale> cartelleDaStoricizzare = cartellaEsattorialeRepository.getCartelleDaStoricizzare(date, stato);

        List<StoricoEvase> listaStorico = cartelleDaStoricizzare.stream().map(cartellaEsattoriale -> {
            StoricoEvase s = new StoricoEvase();
            s.setIdCartellaOld(String.valueOf(cartellaEsattoriale.getId()));
            s.setDescrizioneOld(cartellaEsattoriale.getDescrizione());
            s.setImportoOld(cartellaEsattoriale.getImporto());
            s.setDataCreazioneOld(cartellaEsattoriale.getDataCreazione());
            s.setNomeContribuenteOld(cartellaEsattoriale.getContribuente().getNome());
            s.setCognomeContribuenteOld(cartellaEsattoriale.getContribuente().getCognome());
            s.setCodiceFiscaleOld(cartellaEsattoriale.getContribuente().getCodiceFiscale());
            s.setDataStoricizzazione(LocalDate.now());
            return s;
        }).collect(Collectors.toList());

        return repository.saveAll(listaStorico);
    }
}
