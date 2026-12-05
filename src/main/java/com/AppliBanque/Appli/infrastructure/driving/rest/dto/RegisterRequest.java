package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

public record RegisterRequest(String login,
                              String password,
                              String firstName,
                              String lastName) {}