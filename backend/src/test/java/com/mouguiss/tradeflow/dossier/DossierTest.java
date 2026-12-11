package com.mouguiss.tradeflow.dossier;

import com.mouguiss.tradeflow.importateur.Importateur;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DossierTest {

    private Dossier nouveauDossier() {
        Importateur imp = new Importateur("SOBEMAP SA", "3201900000001", null, null);
        return new Dossier("TF-2026-000001", TypeOperation.IMPORT, "Riz en sacs de 50 kg",
                new BigDecimal("12500000.00"), "XOF", "Thaïlande", imp);
    }

    @Test
    void unNouveauDossierEstEnBrouillonAvecUnHistorique() {
        Dossier d = nouveauDossier();
        assertThat(d.getStatut()).isEqualTo(StatutDossier.BROUILLON);
        assertThat(d.getHistorique()).hasSize(1);
    }

    @Test
    void uneTransitionValideChangeLeStatutEtTraceLHistorique() {
        Dossier d = nouveauDossier();
        d.changerStatut(StatutDossier.SOUMIS, null);
        assertThat(d.getStatut()).isEqualTo(StatutDossier.SOUMIS);
        assertThat(d.getHistorique()).hasSize(2);
        assertThat(d.getHistorique().get(1).getAncienStatut()).isEqualTo(StatutDossier.BROUILLON);
    }

    @Test
    void uneTransitionInterditeEstRefusee() {
        Dossier d = nouveauDossier();
        assertThatThrownBy(() -> d.changerStatut(StatutDossier.VALIDE, null))
                .isInstanceOf(IllegalStateException.class);
        assertThat(d.getStatut()).isEqualTo(StatutDossier.BROUILLON);
    }

    @Test
    void unRejetSansMotifEstRefuse() {
        Dossier d = nouveauDossier();
        d.changerStatut(StatutDossier.SOUMIS, null);
        d.changerStatut(StatutDossier.EN_VERIFICATION, null);
        assertThatThrownBy(() -> d.changerStatut(StatutDossier.REJETE, "  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void unRejetAvecMotifEnregistreLeMotif() {
        Dossier d = nouveauDossier();
        d.changerStatut(StatutDossier.SOUMIS, null);
        d.changerStatut(StatutDossier.EN_VERIFICATION, null);
        d.changerStatut(StatutDossier.REJETE, "Facture commerciale manquante");
        assertThat(d.getStatut()).isEqualTo(StatutDossier.REJETE);
        assertThat(d.getMotifRejet()).isEqualTo("Facture commerciale manquante");
    }
}