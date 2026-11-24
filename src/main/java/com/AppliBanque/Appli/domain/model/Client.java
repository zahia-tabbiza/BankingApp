package com.AppliBanque.Appli.domain.model;


import java.util.Objects;

public record Client (ClientId id, Name firstName, Name lastName){
    public Client {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(lastName, "lastName is required");
        Objects.requireNonNull(firstName, "firstName is required");
    }

    public record Name(String value){
        public Name {
            if (value == null || value.trim().isEmpty()){
                throw new IllegalArgumentException("Name cannot be null ");
            }
            value = value.trim();
        }
    }

}
