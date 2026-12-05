package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import com.AppliBanque.Appli.domain.model.Account;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Schéma d'un compte bancaire")

public record AccountDTO (
                @Schema(description = "ID du compte", example = "01ARZ3N....")
                String id,

                @Schema(description = "ID du client", example = "01ARZ3N....")
                String ownerId,

                @Schema(description = "Solde du compte", example = "200,23")
                double balance,

                @Schema(description = "Type de compte", example = "PEL")
                String type,

                @Schema(description = "Nom du compte", example = "PEL de Julie")
                String name) {

            public static AccountDTO convertToData(Account account) {
            return new AccountDTO(
                    account.id().value(),
                    account.ownerId().value(),
                    account.balance(),
                    account.type().name(),
                    account.name().value()
            );
                }
}
