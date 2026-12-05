package com.AppliBanque.Appli.domain.usecase;
import com.AppliBanque.Appli.domain.exception.ClientAlreadyExistsException;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.Client.Name;

public class CreateClient {
    private final ClientRepository clientRepository;

    public CreateClient(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    public Client create(Name firstName, Name lastName){

        if (clientRepository.existsBy(firstName, lastName)){
            throw new ClientAlreadyExistsException("Le client "+ firstName.value() + " " + lastName.value() + " existe déjà");
        }

        Client client =  new Client (Id.generateId(), firstName, lastName);
        return clientRepository.save(client);
    }

}
