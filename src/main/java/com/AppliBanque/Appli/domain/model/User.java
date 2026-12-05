package com.AppliBanque.Appli.domain.model;

public record User (Id id, Login login, Password password, Id clientId){

    public record Login (String value){
        public Login {
            if (value == null || value.trim().isEmpty()){
                throw new IllegalArgumentException("Login cannot be null ");
            }
            value = value.trim().toLowerCase();
        }
    }
    public record Password (String value){
        public Password {
            if (value == null || value.trim().isEmpty()){
                throw new IllegalArgumentException("Password cannot be null ");
            }
            value = value.trim();
        }
    }
}
