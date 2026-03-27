package com.example.gestionecartelleesattoriali.repository.storicoevase;

import com.example.gestionecartelleesattoriali.dto.ContribuenteDTO;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import com.example.gestionecartelleesattoriali.model.storicoevase.StoricoEvase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface StoricoEvaseRepository extends JpaRepository<StoricoEvase,Long>, PagingAndSortingRepository<StoricoEvase, Long>, JpaSpecificationExecutor<StoricoEvase> {

   // public List<StoricoEvase> findByExample(StoricoEvase example);



}
