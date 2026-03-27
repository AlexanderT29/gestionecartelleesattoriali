package com.example.gestionecartelleesattoriali.repository.cartellaesattoriale;


import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.CartellaEsattoriale;
import com.example.gestionecartelleesattoriali.model.cartellaesattoriale.StatoCartella;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CartellaEsattorialeRepository  extends CrudRepository<CartellaEsattoriale, Long> {

    @Query("SELECT ce FROM CartellaEsattoriale ce JOIN ce.contribuente c WHERE ce.dataCreazione <= :dataRiferimento AND ce.stato = :stato")
    public List<CartellaEsattoriale> getCartelleDaStoricizzare(@Param("dataRiferimento")LocalDate data, @Param("stato")StatoCartella stato);
}
