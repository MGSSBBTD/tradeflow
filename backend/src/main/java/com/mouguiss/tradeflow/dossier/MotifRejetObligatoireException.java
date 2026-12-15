package com.mouguiss.tradeflow.dossier;

public class MotifRejetObligatoireException extends IllegalArgumentException {
    public MotifRejetObligatoireException() {
        super("Le motif de rejet est obligatoire");
    }
}
