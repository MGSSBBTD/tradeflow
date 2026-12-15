package com.mouguiss.tradeflow.dossier;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DossierRepository extends JpaRepository<Dossier, Long> {

    /** Pour la page détail : dossier + importateur + historique, en une seule requête. */
    @EntityGraph(attributePaths = {"importateur", "historique"})
    Optional<Dossier> findWithDetailsById(Long id);

    /** Pour la liste paginée : charge l'importateur avec, pour éviter le problème N+1. */
    @EntityGraph(attributePaths = "importateur")
    Page<Dossier> findByStatut(StatutDossier statut, Pageable pageable);

    @EntityGraph(attributePaths = "importateur")
    Page<Dossier> findAllBy(Pageable pageable);

    boolean existsByReference(String reference);

    @Query(value = "SELECT nextval('dossier_reference_seq')", nativeQuery = true)
    Long prochainNumeroReference();
}