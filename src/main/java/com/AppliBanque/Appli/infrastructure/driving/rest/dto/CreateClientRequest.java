package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Requête de création d'un client")
public record CreateClientRequest (

        @Schema(description = "Prénom du client", example = "Jean")
        @NotBlank(message = "Le prénom est obligatoire.")
        @Size(max=50, message="Le prénom ne peut pas dépasser 50 caractères.")
        String firstName,


        @Schema(description = "Nom de famille du client", example = "Dupont")
        @NotBlank(message = "Le nom est obligatoire.")
        @Size(max=50, message="Le nom ne peut pas dépasser 50 caractères.")
        String lastName) {


}
