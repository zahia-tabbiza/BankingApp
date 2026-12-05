package com.AppliBanque.Appli.domain.usecase;

import com.AppliBanque.Appli.domain.model.Account;

import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.AccountRepository;

import java.util.List;


public class ListAccount {
    private final AccountRepository accountRepository;

    public ListAccount (AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public List<Account> findAllByOwnerId(Id ownerId) {
        return accountRepository.findAllByOwnerId(ownerId);
    }


}