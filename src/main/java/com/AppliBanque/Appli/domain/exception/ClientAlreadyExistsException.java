package com.AppliBanque.Appli.domain.exception;

public class ClientAlreadyExistsException
        extends RuntimeException {

    public ClientAlreadyExistsException(
            String message
            ) {
        super(message);

    }

}