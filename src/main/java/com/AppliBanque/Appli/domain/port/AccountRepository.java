package com.AppliBanque.Appli.domain.port;

import com.AppliBanque.Appli.domain.model.Account;
import com.AppliBanque.Appli.domain.model.Id;

import java.util.List;

public interface AccountRepository {
    List<Account> findAllByOwnerId(Id ownerId);
    Account save (Account account);
    Account deleteById(Id accountId);
}
