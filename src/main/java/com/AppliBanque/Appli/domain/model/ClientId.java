package com.AppliBanque.Appli.domain.model;
import com.github.f4b6a3.ulid.UlidCreator;

public record ClientId (String value) {
    public ClientId{
        if (value == null || value.isBlank()){
            throw new IllegalArgumentException("Client ID cannot be empty.");
        }
    }

    public static ClientId generate(){
        return new ClientId (UlidCreator.getUlid().toString());
    }
}
