package com.AppliBanque.Appli.infrastructure.driving.rest;

import com.AppliBanque.Appli.domain.model.Account;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.usecase.CreateAccount;
import com.AppliBanque.Appli.domain.usecase.DeleteAccount;
import com.AppliBanque.Appli.domain.usecase.ListAccount;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.AccountDTO;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.CreateAccountRequest;
import com.AppliBanque.Appli.infrastructure.driving.rest.security.JwtTokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/accounts")
@Tag(name = "Accounts", description = "Gestion des comptes")
@Slf4j
public class AccountController {

    private final ListAccount listAccount;
    private final CreateAccount createAccount;
    private final DeleteAccount deleteAccount;

    public AccountController(
            ListAccount listAccount,
            CreateAccount createAccount,
            DeleteAccount deleteAccount
    ) {
        this.listAccount = listAccount;
        this.createAccount = createAccount;
        this.deleteAccount = deleteAccount;
    }

    @GetMapping
    @Operation(summary = "Liste tous les comptes du client connecté")
    @ApiResponse(responseCode = "200", description = "Liste des comptes")
    public List<AccountDTO> getAllAccounts() {

        Id ownerId = new Id(JwtTokenService.extractId());

        log.info("Listing all accounts for client {}", ownerId);

        List<AccountDTO> result = new ArrayList<>();

        for (Account account : listAccount.findAllByOwnerId(ownerId)) {
            result.add(AccountDTO.convertToData(account));
        }

        return result;
    }

    @PostMapping
    @Operation(summary = "Créer un compte pour le client connecté")
    @ApiResponse(
            responseCode = "200",
            description = "Compte créé",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AccountDTO.class)
            ))
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 400", value = """
                            {
                              "status": 400,
                              "error": "Bad Request",
                              "message": "Tous les champs doivent être remplis.",
                              "timeStamp": "2026.12.05.10.52.42"
                            }
                            """)))
    public AccountDTO createAccount(
            @Valid @RequestBody CreateAccountRequest request
    ) {
        Id ownerId = new Id(JwtTokenService.extractId());

        log.info("Creating a new account {} for client {}",
                request.name(), ownerId);

        Account account = createAccount.create(
                ownerId,
                request.balance(),
                Account.TypeCompte.valueOf(request.type()),
                new Account.Name(request.name())
        );

        return AccountDTO.convertToData(account);
    }

    @DeleteMapping("/{accountId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un compte")
    @ApiResponse(responseCode = "204", description = "Compte supprimé")
    @ApiResponse(responseCode = "404", description = "Compte introuvable",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 404", value = """
                            {
                              "status": 404,
                              "error": "Not Found",
                              "message": "Compte introuvable",
                              "timeStamp": "2026.12.05.10.53.13"
                            }
                            """)))
    public void deleteAccount(
            @PathVariable Id accountId
    ) {
        Id ownerId = new Id(JwtTokenService.extractId());

        log.info("Deleting account {} for client {}", accountId, ownerId);

        deleteAccount.deleteById(ownerId, accountId);
    }
}