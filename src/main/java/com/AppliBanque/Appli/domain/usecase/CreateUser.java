package com.AppliBanque.Appli.domain.usecase;

import com.AppliBanque.Appli.domain.exception.ClientDoesntExistException;
import com.AppliBanque.Appli.domain.exception.UserAlreadyExistsException;
import com.AppliBanque.Appli.domain.model.User;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import com.AppliBanque.Appli.domain.port.UserRepository;

public class CreateUser {
    private final UserRepository userRepository;
    private final ClientRepository clientRepository;
    public CreateUser(
            UserRepository userRepository,
            ClientRepository clientRepository) {
        this.userRepository = userRepository;
        this.clientRepository = clientRepository;
    }

    public User save(User.Login login, User.Password password, Id clientId){
        if (clientRepository.existsById(clientId)){
            throw new ClientDoesntExistException("Le Client avec l'ID : " + clientId.value() + " n'existe pas.");
        }

        if (userRepository.findByLogin(login).isPresent()){
            throw new UserAlreadyExistsException("Le User avec le Login : " + login.value() + " existe déjà");
        }
        User user = new User(Id.generateId(),login,password, clientId);
        return userRepository.save(user);
    }


}
