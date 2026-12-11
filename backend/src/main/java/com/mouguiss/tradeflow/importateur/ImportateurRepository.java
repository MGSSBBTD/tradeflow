package com.mouguiss.tradeflow.importateur;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ImportateurRepository extends JpaRepository<Importateur, Long> {

    Optional<Importateur> findByIfu(String ifu);

    boolean existsByIfu(String ifu);
}