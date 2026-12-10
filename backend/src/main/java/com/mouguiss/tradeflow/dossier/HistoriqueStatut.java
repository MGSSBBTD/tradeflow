package com.mouguiss.tradeflow.dossier;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "historique_statut")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class HistoriqueStatut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "dossier_id", nullable = false)
    private Dossier dossier;

    @Enumerated(EnumType.STRING)
    @Column(name = "ancien_statut", length = 20)
    private StatutDossier ancienStatut;

    @Enumerated(EnumType.STRING)
    @Column(name = "nouveau_statut", nullable = false, length = 20)
    private StatutDossier nouveauStatut;

    @Column(name = "commentaire", length = 500)
    private String commentaire;

    @CreationTimestamp
    @Column(name = "date_changement", nullable = false, updatable = false)
    private Instant dateChangement;

    // Pas "public" : seul Dossier (même package) a le droit de créer un historique
    HistoriqueStatut(Dossier dossier, StatutDossier ancienStatut,
                     StatutDossier nouveauStatut, String commentaire) {
        this.dossier = dossier;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.commentaire = commentaire;
    }
}