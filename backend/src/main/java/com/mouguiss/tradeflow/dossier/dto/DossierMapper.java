package com.mouguiss.tradeflow.dossier.dto;

import com.mouguiss.tradeflow.dossier.Dossier;
import com.mouguiss.tradeflow.dossier.HistoriqueStatut;

public final class DossierMapper {

    private DossierMapper() {
        // classe utilitaire : on ne l'instancie pas
    }

    public static DossierResume versResume(Dossier d) {
        return new DossierResume(
                d.getId(),
                d.getReference(),
                d.getTypeOperation(),
                d.getStatut(),
                d.getImportateur().getRaisonSociale(),
                d.getValeurDeclaree(),
                d.getDevise(),
                d.getDateCreation()
        );
    }

    public static DossierDetail versDetail(Dossier d) {
        return new DossierDetail(
                d.getId(),
                d.getReference(),
                d.getTypeOperation(),
                d.getStatut(),
                d.getDescriptionMarchandise(),
                d.getValeurDeclaree(),
                d.getDevise(),
                d.getPaysProvenance(),
                d.getMotifRejet(),
                d.getImportateur().getId(),
                d.getImportateur().getRaisonSociale(),
                d.getVersion(),
                d.getDateCreation(),
                d.getDateModification(),
                d.getHistorique().stream().map(DossierMapper::versHistorique).toList()
        );
    }

    private static HistoriqueDto versHistorique(HistoriqueStatut h) {
        return new HistoriqueDto(h.getAncienStatut(), h.getNouveauStatut(),
                h.getCommentaire(), h.getDateChangement());
    }
}

