package com.mouguiss.tradeflow.dossier;

public class TransitionInterditeException extends IllegalStateException {
    public TransitionInterditeException(String message) {
        super(message);
    }
}