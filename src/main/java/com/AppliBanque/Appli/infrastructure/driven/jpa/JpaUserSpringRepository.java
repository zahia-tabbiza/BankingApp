package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaUserSpringRepository extends JpaRepository<UserEntity, String> {
    Optional<UserEntity> findByLogin(String login);
}