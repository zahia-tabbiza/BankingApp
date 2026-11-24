package com.AppliBanque.Appli.infrastructure.driving.rest;

import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.Client.Name;
import com.AppliBanque.Appli.domain.usecase.CreateClient;
import com.AppliBanque.Appli.domain.usecase.ListClient;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.ClientDTO;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.CreateClientRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/clients")
@Tag(name = "Clients", description = "Gestion des clients")
@Slf4j
public class ClientController {

    private final ListClient listClient;
    private final CreateClient createClient;

    public ClientController(ListClient listClient, CreateClient createClient) {
        this.listClient = listClient;
        this.createClient = createClient;
    }

    @GetMapping
    @Operation(summary = "Liste tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    public List<ClientDTO> getAllClient() {
        log.info("GetAll");
        List<ClientDTO> result = new ArrayList<>();
        for (Client client : listClient.findAll()) {
            result.add(ClientDTO.convertToData(client));
        }
        return result;
    }

    @PostMapping
    @Operation(summary = "Créer un client")
    @ApiResponse(
            responseCode = "201",
            description = "Client créé",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ClientDTO.class)
            ))
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 400", value = """
                            {
                              "status": 400,
                              "error": "Bad Request",
                              "message": "Tous les champs doivent être remplis.",
                              "timeStamp": "2026.11.24.10.52.42"
                            }
                            """)))
    @ApiResponse(responseCode = "405", description = "Méthode non authorisée",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 405", value = """
                            {
                              "status": 405,
                              "error": "Method Not Allowed",
                              "message": "La méthode DELETE n'est pas authorisée pour cette ressource.",
                              "timeStamp": "2026.11.24.10.54.13"
                            }
                            """)))
    @ApiResponse(responseCode = "409", description = "Client existe déjà",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 409", value = """
                            {
                              "status": 409,
                              "error": "Conflict",
                              "message": "Le client Jean Dupont existe déjà",
                              "timeStamp": "2026.11.24.10.53.13"
                            }
                            """)))
    private ClientDTO createClient(@Valid @RequestBody CreateClientRequest request) {
        Client client = createClient.create(new Name(request.firstName()), new Name(request.lastName()));
        return ClientDTO.convertToData(client);
    }
}
