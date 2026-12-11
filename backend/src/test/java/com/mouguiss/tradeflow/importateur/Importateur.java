package com.mouguiss.tradeflow.importateur;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "importateur")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Importateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "raison_sociale", nullable = false, length = 200)
    private String raisonSociale;

    @Column(name = "ifu", nullable = false, unique = true, length = 20)
    private String ifu;

    @Setter
    @Column(name = "email", length = 150)
    private String email;

    @Setter
    @Column(name = "telephone", length = 30)
    private String telephone;

    @CreationTimestamp
    @Column(name = "date_creation", nullable = false, updatable = false)
    private Instant dateCreation;

    public Importateur(String raisonSociale, String ifu, String email, String telephone) {
        this.raisonSociale = raisonSociale;
        this.ifu = ifu;
        this.email = email;
        this.telephone = telephone;
    }
}

