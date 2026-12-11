package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.StatutDossier;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangerStatutRequest(
        @NotNull StatutDossier statut,
        @Size(max = 500) String commentaire
) {}