package com.AppliBanque.Appli.domain.exception;

public class UserNotLoggedInException
        extends RuntimeException {

    public UserNotLoggedInException(
            String message
            ) {
        super(message);

    }

}