package com.statementlabs.parking.domain.repository;

import com.statementlabs.parking.domain.model.Spot;

import java.util.List;
import java.util.Optional;

/**
 * Contrato do repositório de vagas.
 * Definido no Domain — implementado na Infrastructure.
 * O Domain não sabe (nem quer saber) que existe JPA ou PostgreSQL.
 */
public interface SpotRepository {

    Optional<Spot> findFirstAvailable();

    List<Spot> findAll();

    List<Spot> findAllAvailable();

    List<Spot> findAllOccupied();

    Spot save(Spot spot);
}