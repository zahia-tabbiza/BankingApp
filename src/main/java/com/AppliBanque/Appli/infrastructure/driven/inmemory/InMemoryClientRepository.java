package com.AppliBanque.Appli.infrastructure.driven.inmemory;

import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.Client.Name;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
/*
@Slf4j
public class InMemoryClientRepository implements ClientRepository {
    private final List<Client> clients = new ArrayList<>();

    @Override
    public List<Client> findAll() {

        log.debug("Retrieving all clients");
        return new ArrayList<>(clients);
    }

    ;

    @Override
    public Client save(Client client) {

        clients.add(client);
        log.debug("Saved client {} {} with id {}", client.firstName(), client.lastName(), client.id());
        return client;
    }

    ;

    @Override
    public boolean existsBy(Name firstName, Name lastName) {
        log.debug("Searches if client {} {} already exists", firstName, lastName);
        return clients.stream()
                .anyMatch(client ->
                        client.firstName().value().equalsIgnoreCase(firstName.value())
                                && client.lastName().value().equalsIgnoreCase(lastName.value()));
    }

    ;
}
*/