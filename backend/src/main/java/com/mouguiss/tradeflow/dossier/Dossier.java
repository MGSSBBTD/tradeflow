package com.mouguiss.tradeflow.dossier;

import com.mouguiss.tradeflow.importateur.Importateur;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "dossier")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Dossier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference", nullable = false, unique = true, length = 30)
    private String reference;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_operation", nullable = false, length = 10)
    private TypeOperation typeOperation;

    @Column(name = "description_marchandise", nullable = false, length = 500)
    private String descriptionMarchandise;

    @Column(name = "valeur_declaree", nullable = false, precision = 15, scale = 2)
    private BigDecimal valeurDeclaree;

    @Column(name = "devise", nullable = false, length = 3)
    private String devise;

    @Column(name = "pays_provenance", nullable = false, length = 100)
    private String paysProvenance;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 20)
    private StatutDossier statut;

    @Column(name = "motif_rejet", length = 500)
    private String motifRejet;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "importateur_id", nullable = false)
    private Importateur importateur;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name = "date_creation", nullable = false, updatable = false)
    private Instant dateCreation;

    @UpdateTimestamp
    @Column(name = "date_modification", nullable = false)
    private Instant dateModification;

    @OneToMany(mappedBy = "dossier", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<HistoriqueStatut> historique = new ArrayList<>();

    public Dossier(String reference, TypeOperation typeOperation, String descriptionMarchandise,
                   BigDecimal valeurDeclaree, String devise, String paysProvenance,
                   Importateur importateur) {
        this.reference = reference;
        this.typeOperation = typeOperation;
        this.descriptionMarchandise = descriptionMarchandise;
        this.valeurDeclaree = valeurDeclaree;
        this.devise = devise;
        this.paysProvenance = paysProvenance;
        this.importateur = importateur;
        this.statut = StatutDossier.BROUILLON;
        this.historique.add(new HistoriqueStatut(this, null, StatutDossier.BROUILLON, "Création du dossier"));
    }

    /** Seul moyen de changer le statut : la règle métier est appliquée ici, nulle part ailleurs. */
    public void changerStatut(StatutDossier cible, String commentaire) {
        if (!statut.peutPasserA(cible)) {
            throw new IllegalStateException("Transition interdite : " + statut + " -> " + cible);
        }
        if (cible == StatutDossier.REJETE) {
            if (commentaire == null || commentaire.isBlank()) {
                throw new IllegalArgumentException("Le motif de rejet est obligatoire");
            }
            this.motifRejet = commentaire;
        }
        this.historique.add(new HistoriqueStatut(this, statut, cible, commentaire));
        this.statut = cible;
    }

    /** Lecture seule : personne ne peut ajouter un historique sans passer par changerStatut. */
    public List<HistoriqueStatut> getHistorique() {
        return Collections.unmodifiableList(historique);
    }
}