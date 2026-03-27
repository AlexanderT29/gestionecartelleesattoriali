package com.example.gestionecartelleesattoriali.service.contribuente;

import com.example.gestionecartelleesattoriali.dto.ReportContribuentiDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.example.gestionecartelleesattoriali.repository.contribuente.ContribuenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ContribuenteServiceImpl implements ContribuenteService{

    @Autowired
    private ContribuenteRepository repository;

    @Override
    public List<Contribuente> listAllElements(boolean eager) {
        return repository.findAll();
    }

    @Override
    public Contribuente caricaSingoloElemento(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Contribuente inserisciNuovo(Contribuente contribuenteInstance) {
        return repository.save(contribuenteInstance);
    }

    @Override
    @Transactional
    public Contribuente aggiorna(Contribuente contribuenteInstance) {
        return repository.save(contribuenteInstance);
    }

    @Override
    @Transactional
    public void rimuovi(Long idToRemove) {
        repository.deleteById(idToRemove);
    }

    @Override
    @Transactional
    public Boolean verificaInContenzioso(Long id) {
        Boolean inContenzioso = repository.cercaContenzioso(id, StatoCartella.IN_CONTENZIOSO);
        return inContenzioso;
    }

    @Override
    public ReportContribuentiDTO generaReport() {
        return new ReportContribuentiDTO(
                repository.getTotaleCartele(),
                repository.getSommaTotaleStato(StatoCartella.CONCLUSA),
                repository.getSommaTotaleStato(StatoCartella.IN_CONTENZIOSO)
        );
    }
}
