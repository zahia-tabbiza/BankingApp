package com.AppliBanque.Appli.domain.usecase;

import com.AppliBanque.Appli.domain.exception.ClientDoesntExistException;
import com.AppliBanque.Appli.domain.model.Account;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.AccountRepository;
import com.AppliBanque.Appli.domain.port.ClientRepository;

public class DeleteAccount {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;
    public DeleteAccount(
            AccountRepository accountRepository,
            ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account deleteById(Id ownerId, Id accountId){
        if (clientRepository.existsById(ownerId)){
            throw new ClientDoesntExistException("Le Client avec l'ID : " + ownerId.value() + " n'existe pas.");
        }
        return accountRepository.deleteById(accountId);
    }
}