package com.example.gestionecartelleesattoriali.repository.contribuente;

import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ContribuenteRepository extends JpaRepository<Contribuente,Long>, PagingAndSortingRepository<Contribuente, Long>, JpaSpecificationExecutor<Contribuente> {

    @Query("SELECT COUNT(ce) > 0 FROM CartellaEsattoriale ce WHERE ce.contribuente.id = :id AND ce.stato = :stato")
    public Boolean cercaContenzioso(@Param("id") Long id, @Param("stato") StatoCartella stato);

    @Query("SELECT COALESCE(SUM(ce.importo), 0) FROM CartellaEsattoriale ce")
    public Double getTotaleCartele();

    @Query("SELECT COALESCE(SUM(ce.importo), 0) FROM CartellaEsattoriale ce WHERE ce.stato = :stato")
    public Double getSommaTotaleStato(@Param("stato") StatoCartella stato);

}
