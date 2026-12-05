package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaAccountSpringRepository
        extends JpaRepository<AccountEntity, String> {

    List<AccountEntity> findAllByOwnerId(String ownerId);
}