package com.example.gestionecartelleesattoriali.repository.contribuente;

import com.example.gestionecartelleesattoriali.model.contribuente.Contribuente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class CustomContribuenteRepositoryImpl implements CustomContribuenteRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Contribuente> findByExample(Contribuente example) {
        return List.of();
    }
}
