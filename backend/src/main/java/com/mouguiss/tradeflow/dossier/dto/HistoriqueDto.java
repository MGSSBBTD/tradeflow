package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.StatutDossier;

import java.time.Instant;

public record HistoriqueDto(
        StatutDossier ancienStatut,
        StatutDossier nouveauStatut,
        String commentaire,
        Instant dateChangement
) {}
