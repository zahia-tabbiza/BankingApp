package com.AppliBanque.Appli.domain.model;
import com.github.f4b6a3.ulid.UlidCreator;

public record Id(String value) {
    public Id {
        if (value == null || value.isBlank()){
            throw new IllegalArgumentException("Client ID cannot be empty.");
        }
    }

    public static Id generateId(){
        return new Id(UlidCreator.getUlid().toString());
    }
}
