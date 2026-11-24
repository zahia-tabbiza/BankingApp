package com.AppliBanque.Appli.domain.usecase;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import com.AppliBanque.Appli.domain.model.Client;
import java.util.List;


public class ListClient {
    private final ClientRepository clientRepository;

    public ListClient (ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    public List<Client> findAll(){
        return clientRepository.findAll();
    }
}
