-- Entreprise qui importe ou exporte
CREATE TABLE importateur (
    id              BIGSERIAL PRIMARY KEY,
    raison_sociale  VARCHAR(200) NOT NULL,
    ifu             VARCHAR(20)  NOT NULL UNIQUE,   -- Identifiant Fiscal Unique
    email           VARCHAR(150),
    telephone       VARCHAR(30),
    date_creation   TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Dossier d'import/export déposé par un opérateur
CREATE TABLE dossier (
    id                       BIGSERIAL PRIMARY KEY,
    reference                VARCHAR(30)    NOT NULL UNIQUE,
    type_operation           VARCHAR(10)    NOT NULL,
    description_marchandise  VARCHAR(500)   NOT NULL,
    valeur_declaree          NUMERIC(15, 2) NOT NULL,
    devise                   VARCHAR(3)     NOT NULL DEFAULT 'XOF',
    pays_provenance          VARCHAR(100)   NOT NULL,
    statut                   VARCHAR(20)    NOT NULL DEFAULT 'BROUILLON',
    motif_rejet              VARCHAR(500),
    importateur_id           BIGINT         NOT NULL REFERENCES importateur (id),
    version                  BIGINT         NOT NULL DEFAULT 0,
    date_creation            TIMESTAMPTZ    NOT NULL DEFAULT now(),
    date_modification        TIMESTAMPTZ    NOT NULL DEFAULT now(),

    CONSTRAINT ck_dossier_type   CHECK (type_operation IN ('IMPORT', 'EXPORT')),
    CONSTRAINT ck_dossier_statut CHECK (statut IN ('BROUILLON', 'SOUMIS', 'EN_VERIFICATION', 'VALIDE', 'REJETE')),
    CONSTRAINT ck_dossier_valeur CHECK (valeur_declaree >= 0),
    CONSTRAINT ck_dossier_motif  CHECK (statut <> 'REJETE' OR motif_rejet IS NOT NULL)
);

CREATE INDEX idx_dossier_importateur ON dossier (importateur_id);
CREATE INDEX idx_dossier_statut      ON dossier (statut);

-- Trace de chaque changement de statut
CREATE TABLE historique_statut (
    id               BIGSERIAL PRIMARY KEY,
    dossier_id       BIGINT       NOT NULL REFERENCES dossier (id) ON DELETE CASCADE,
    ancien_statut    VARCHAR(20),
    nouveau_statut   VARCHAR(20)  NOT NULL,
    commentaire      VARCHAR(500),
    date_changement  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_historique_dossier ON historique_statut (dossier_id);