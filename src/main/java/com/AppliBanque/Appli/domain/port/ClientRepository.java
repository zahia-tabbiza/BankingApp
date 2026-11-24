package com.AppliBanque.Appli.domain.port;

import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.Client.Name;
import java.util.List;

public interface ClientRepository {
    List<Client> findAll();
    Client save(Client client);
    boolean existsBy(Name firstName, Name lastName);
}
