
package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.domain.model.Account;
import com.AppliBanque.Appli.domain.model.Account.Name;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.port.AccountRepository;
import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.AccountEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Slf4j
public class JpaAccountRepository implements AccountRepository {

    private final JpaAccountSpringRepository jpaRepository;

    public JpaAccountRepository(JpaAccountSpringRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Account> findAllByOwnerId(Id ownerId) {
        List<AccountEntity> entities =
                jpaRepository.findAllByOwnerId(ownerId.value());

        return entities.stream()
                .map(e -> new Account(
                        new Id(e.getId()),
                        new Id(e.getOwnerId()),
                        e.getBalance(),
                        e.getType(),
                        new Name(e.getName())
                ))
                .toList();
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = new AccountEntity(
                account.id().value(),
                account.ownerId().value(),
                account.balance(),
                account.type(),
                account.name().value()
        );

        AccountEntity saved = jpaRepository.save(entity);

        return new Account(
                new Id(saved.getId()),
                new Id(saved.getOwnerId()),
                saved.getBalance(),
                saved.getType(),
                new Name(saved.getName())
        );
    }

    @Override
    public Account deleteById(Id accountId) {
        jpaRepository.deleteById(accountId.value());
        return null;
    }
}
