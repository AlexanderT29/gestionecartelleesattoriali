package com.example.gestionecartelleesattoriali.repository.contribuente;

import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;

import java.util.List;

public interface CustomContribuenteRepository {

    public List<Contribuente> findByExample(Contribuente example);
}
