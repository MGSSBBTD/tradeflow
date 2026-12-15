package com.mouguiss.tradeflow.dossier;

import com.mouguiss.tradeflow.commun.RessourceIntrouvableException;
import com.mouguiss.tradeflow.dossier.dto.*;
import com.mouguiss.tradeflow.importateur.Importateur;
import com.mouguiss.tradeflow.importateur.ImportateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DossierService {

    private final DossierRepository dossierRepository;
    private final ImportateurRepository importateurRepository;

    public Page<DossierResume> lister(StatutDossier statut, Pageable pageable) {
        Page<Dossier> page = (statut == null)
                ? dossierRepository.findAllBy(pageable)
                : dossierRepository.findByStatut(statut, pageable);
        return page.map(DossierMapper::versResume);
    }

    public DossierDetail detail(Long id) {
        return DossierMapper.versDetail(trouver(id));
    }

    @Transactional
    public DossierDetail creer(CreerDossierRequest req) {
        Importateur importateur = importateurRepository.findById(req.importateurId())
                .orElseThrow(() -> new RessourceIntrouvableException(
                        "Importateur " + req.importateurId() + " introuvable"));

        Dossier dossier = new Dossier(
                genererReference(),
                req.typeOperation(),
                req.descriptionMarchandise(),
                req.valeurDeclaree(),
                req.devise().toUpperCase(),
                req.paysProvenance(),
                importateur
        );
        return DossierMapper.versDetail(dossierRepository.save(dossier));
    }

    @Transactional
    public DossierDetail changerStatut(Long id, ChangerStatutRequest req) {
        Dossier dossier = trouver(id);
        dossier.changerStatut(req.statut(), req.commentaire());
        // flush : écrit tout de suite en base pour récupérer la nouvelle version et la date à jour
        return DossierMapper.versDetail(dossierRepository.saveAndFlush(dossier));
    }

    private Dossier trouver(Long id) {
        return dossierRepository.findWithDetailsById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Dossier " + id + " introuvable"));
    }

    private String genererReference() {
        return "TF-%d-%06d".formatted(Year.now().getValue(), dossierRepository.prochainNumeroReference());
    }
}