package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import com.AppliBanque.Appli.domain.model.Client;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Schéma d'un client")
public record ClientDTO(
                        @Schema(description = "ID du client", example = "01ARZ3N....")

                        String id,

                        @Schema(description = "Prénom du client", example = "Jean")

                        String firstName,

                        @Schema(description = "Nom de famille du client", example = "Dupont")

                        String lastName) {

    public static ClientDTO convertToData(Client client) {
        return new ClientDTO(client.id().value(),
                             client.firstName().value(),
                             client.lastName().value());
    }
}
