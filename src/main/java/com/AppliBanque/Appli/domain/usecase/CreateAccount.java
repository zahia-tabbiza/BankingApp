package com.AppliBanque.Appli.domain.usecase;

import com.AppliBanque.Appli.domain.exception.ClientDoesntExistException;
import com.AppliBanque.Appli.domain.model.Account;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.AccountRepository;
import com.AppliBanque.Appli.domain.port.ClientRepository;

public class CreateAccount {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;
    public CreateAccount(
            AccountRepository accountRepository,
            ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account create(Id ownerId, double balance, Account.TypeCompte type, Account.Name name){
        if (clientRepository.existsById(ownerId)){
            throw new ClientDoesntExistException("Le Client avec l'ID : " + ownerId.value() + " n'existe pas.");
        }
        Account account = new Account(Id.generateId(),ownerId,balance,type,name);
        return accountRepository.save(account);
    }
}
