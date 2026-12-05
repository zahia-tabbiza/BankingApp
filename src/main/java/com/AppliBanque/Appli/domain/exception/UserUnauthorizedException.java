package com.AppliBanque.Appli.domain.exception;

public class UserUnauthorizedException
        extends RuntimeException {

    public UserUnauthorizedException(
            String message
            ) {
        super(message);

    }

}