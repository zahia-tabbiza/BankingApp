
package com.AppliBanque.Appli.infrastructure.driving.rest;

import com.AppliBanque.Appli.domain.exception.ClientAlreadyExistsException;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {



    // BAD REQUEST 400 - Missing or invalid fields
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        log.warn("Validation error - Path: {}, Message: {}",
                request.getRequestURI(), ex.getMessage());

        String message = "Tous les champs doivent être remplis.";

        var error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                message,
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }

    // NOT FOUND 404 - Wrong route
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            NoResourceFoundException ex,
            HttpServletRequest request) {

        log.warn("Resource not found - Path: {}",
                request.getRequestURI());

        String message = "La route n'a pas été trouvée.";

        var error = new ErrorResponse(
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                message,
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    // METHOD NOT ALLOWED 405 - Unsupported HTTP method
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex,
            HttpServletRequest request) {

        log.warn("Method not allowed - Path: {}, Method: {}",
                request.getRequestURI(), ex.getMethod());

        String message = "La méthode " + ex.getMethod()
                + " n'est pas autorisée pour cette ressource.";

        var error = new ErrorResponse(
                HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase(),
                message,
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(error);
    }

    // CONFLICT 409 - Client already exists
    @ExceptionHandler(ClientAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleClientAlreadyExists(
            ClientAlreadyExistsException ex,
            HttpServletRequest request) {

        log.warn("Client already exists - Path: {}, Message: {}",
                request.getRequestURI(), ex.getMessage());

        var error = new ErrorResponse(
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(error);
    }

    // INTERNAL SERVER ERROR 500 - Unexpected error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericError(
            Exception ex,
            HttpServletRequest request) {

        log.error("Internal server error - Path: {}",
                request.getRequestURI(), ex);

        String message = "Une erreur interne est survenue.";

        var error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                message,
                Instant.now()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}
