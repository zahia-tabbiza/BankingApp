package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateAccountRequest (
        @Schema(description = "Solde du compte", example = "200,23")
        double balance,

        @Schema(description = "Type de compte", example = "PEL")
        String type,

        @Schema(description = "Nom du compte", example = "PEL de Julie")
        String name) {
}
