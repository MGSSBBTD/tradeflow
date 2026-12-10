package com.mouguiss.tradeflow.dossier;

public enum StatutDossier {
    BROUILLON,
    SOUMIS,
    EN_VERIFICATION,
    VALIDE,
    REJETE;

    public boolean peutPasserA(StatutDossier cible) {
        return switch (this) {
            case BROUILLON -> cible == SOUMIS;
            case SOUMIS -> cible == EN_VERIFICATION;
            case EN_VERIFICATION -> cible == VALIDE || cible == REJETE;
            case VALIDE, REJETE -> false;
        };
    }

    public boolean estFinal() {
        return this == VALIDE || this == REJETE;
    }
}