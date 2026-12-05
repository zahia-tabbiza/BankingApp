package com.AppliBanque.Appli.domain.model;


import java.util.Arrays;

import java.util.Objects;


public record Account(Id id, Id ownerId, double balance, TypeCompte type, Name name) {
    public Account {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(ownerId, "owner is required");
        Objects.requireNonNull(type, "type is required");
        Objects.requireNonNull(name, "name is required");
    }


    public enum TypeCompte {
        COURANT,
        EPARGNE,
        LIVRET_A,
        PEA,
        PEL,
        LEP,
        CEL,
        LDDS
    }

    public record Name(String value) {
        public Name {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null");
            }
            value = value.trim();
        }
    }
}
