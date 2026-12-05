package com.AppliBanque.Appli.infrastructure.driving.rest;

import com.AppliBanque.Appli.domain.exception.UserUnauthorizedException;
import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.User;
import com.AppliBanque.Appli.domain.model.User.Login;
import com.AppliBanque.Appli.domain.usecase.CreateClient;
import com.AppliBanque.Appli.domain.usecase.CreateUser;
import com.AppliBanque.Appli.domain.usecase.FindUser;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.AuthResponse;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.LoginRequest;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.RegisterRequest;
import com.AppliBanque.Appli.infrastructure.driving.rest.security.JwtTokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("api/auth")
@Tag(name = "Authentification", description = "Gestion de l'authentification des utilisateurs")
@Slf4j
public class AuthController {

    private final CreateClient createClient;
    private final CreateUser createUser;
    private final FindUser findUser;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthController(CreateClient createClient,
                          CreateUser createUser,
                          FindUser findUser,
                          PasswordEncoder passwordEncoder,
                          JwtTokenService jwtTokenService) {
        this.createClient = createClient;
        this.createUser = createUser;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
        this.findUser = findUser;
    }

    ;


    @PostMapping("/register")
    @Transactional(rollbackFor = Exception.class)
    @Operation(summary = "Créer un utilisateur et son client")
    @ApiResponse(
            responseCode = "200",
            description = "Utilisateur créé, un token JWT est retourné",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AuthResponse.class)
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
    @ApiResponse(responseCode = "409", description = "Login déjà utilisé",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 409", value = """
                            {
                              "status": 409,
                              "error": "Conflict",
                              "message": "Le login jean.dupont existe déjà",
                              "timeStamp": "2026.12.05.10.53.13"
                            }
                            """)))
    public AuthResponse createUser(
            @Valid @RequestBody RegisterRequest request) {

        log.info("Creating a new client {} {}", request.firstName(), request.lastName());

        Client client = createClient.create(
                new Client.Name(request.firstName()),
                new Client.Name(request.lastName())
        );

        log.info("Creating a new user for the client ID {}", client.id());

        User user = createUser.save(
                new User.Login(request.login()),
                new User.Password(passwordEncoder.encode(request.password())),
                client.id()
        );

        String token = jwtTokenService.generate(
                user.login().value(),
                Map.of("id", user.clientId().value())
        );

        return new AuthResponse(token, user.login().value(), client.id().value());
    }
    @PostMapping("/login")
    @Operation(summary = "Connecter un utilisateur")
    @ApiResponse(
            responseCode = "200",
            description = "Connexion réussie, un token JWT est retourné",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AuthResponse.class)
            ))
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 400", value = """
                            {
                              "status": 400,
                              "error": "Bad Request",
                              "message": "Tous les champs doivent être remplis.",
                              "timeStamp": "2026.12.05.10.54.13"
                            }
                            """)))
    @ApiResponse(responseCode = "401", description = "Identifiants incorrects",
            content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(name = "Erreur 401", value = """
                            {
                              "status": 401,
                              "error": "Unauthorized",
                              "message": "Invalid credentials",
                              "timeStamp": "2026.12.05.10.55.02"
                            }
                            """)))
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {

        Optional<User> user = findUser.findByLogin(
                new Login(request.login())
        );

        if (user.isEmpty()) {
            throw new UserUnauthorizedException("User not found");
        }

        User authenticatedUser = user.get();

        if (!passwordEncoder.matches(
                request.password(),
                authenticatedUser.password().value()
        )) {
            throw new UserUnauthorizedException("Invalid credentials");
        }

        String token = jwtTokenService.generate(
                authenticatedUser.login().value(),
                Map.of("id", authenticatedUser.clientId().value())
        );

        return new AuthResponse(
                token,
                authenticatedUser.login().value(),
                authenticatedUser.clientId().value()
        );
    }

}