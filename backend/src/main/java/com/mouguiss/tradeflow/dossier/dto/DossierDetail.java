package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.StatutDossier;
import com.mouguiss.tradeflow.dossier.TypeOperation;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record DossierDetail(
        Long id,
        String reference,
        TypeOperation typeOperation,
        StatutDossier statut,
        String descriptionMarchandise,
        BigDecimal valeurDeclaree,
        String devise,
        String paysProvenance,
        String motifRejet,
        Long importateurId,
        String importateur,
        Long version,
        Instant dateCreation,
        Instant dateModification,
        List<HistoriqueDto> historique
) {}

