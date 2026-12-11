package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.StatutDossier;
import com.mouguiss.tradeflow.dossier.TypeOperation;

import java.math.BigDecimal;
import java.time.Instant;

public record DossierResume(
        Long id,
        String reference,
        TypeOperation typeOperation,
        StatutDossier statut,
        String importateur,
        BigDecimal valeurDeclaree,
        String devise,
        Instant dateCreation
) {}