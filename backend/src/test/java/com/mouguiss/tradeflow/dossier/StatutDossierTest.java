package com.mouguiss.tradeflow.dossier;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StatutDossierTest {

    @Test
    void brouillonPeutEtreSoumis() {
        assertThat(StatutDossier.BROUILLON.peutPasserA(StatutDossier.SOUMIS)).isTrue();
    }

    @Test
    void soumisPasseEnVerification() {
        assertThat(StatutDossier.SOUMIS.peutPasserA(StatutDossier.EN_VERIFICATION)).isTrue();
    }

    @Test
    void enVerificationPeutEtreValideOuRejete() {
        assertThat(StatutDossier.EN_VERIFICATION.peutPasserA(StatutDossier.VALIDE)).isTrue();
        assertThat(StatutDossier.EN_VERIFICATION.peutPasserA(StatutDossier.REJETE)).isTrue();
    }

    @Test
    void onNePeutPasSauterUneEtape() {
        assertThat(StatutDossier.BROUILLON.peutPasserA(StatutDossier.VALIDE)).isFalse();
        assertThat(StatutDossier.SOUMIS.peutPasserA(StatutDossier.REJETE)).isFalse();
    }

    @Test
    void onNePeutPasRevenirEnArriere() {
        assertThat(StatutDossier.SOUMIS.peutPasserA(StatutDossier.BROUILLON)).isFalse();
    }

    @Test
    void lesStatutsFinauxNeChangentPlus() {
        for (StatutDossier cible : StatutDossier.values()) {
            assertThat(StatutDossier.VALIDE.peutPasserA(cible)).isFalse();
            assertThat(StatutDossier.REJETE.peutPasserA(cible)).isFalse();
        }
        assertThat(StatutDossier.VALIDE.estFinal()).isTrue();
        assertThat(StatutDossier.REJETE.estFinal()).isTrue();
        assertThat(StatutDossier.BROUILLON.estFinal()).isFalse();
    }
}