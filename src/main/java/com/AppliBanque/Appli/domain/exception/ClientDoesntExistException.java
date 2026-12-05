package com.AppliBanque.Appli.domain.exception;

public class ClientDoesntExistException
        extends RuntimeException {

    public ClientDoesntExistException(
            String message
            ) {
        super(message);

    }

}