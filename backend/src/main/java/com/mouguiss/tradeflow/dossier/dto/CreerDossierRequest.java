package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.TypeOperation;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreerDossierRequest(
        @NotNull TypeOperation typeOperation,
        @NotBlank @Size(max = 500) String descriptionMarchandise,
        @NotNull @DecimalMin("0.00") @Digits(integer = 13, fraction = 2) BigDecimal valeurDeclaree,
        @NotBlank @Size(min = 3, max = 3) String devise,
        @NotBlank @Size(max = 100) String paysProvenance,
        @NotNull Long importateurId
) {}