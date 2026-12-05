package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.model.User;
import com.AppliBanque.Appli.domain.port.UserRepository;
import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepository implements UserRepository {
    private final JpaUserSpringRepository jpaRepository;
    public JpaUserRepository(JpaUserSpringRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public User save(User user) {

            UserEntity entity = new UserEntity(
                    user.id().value(),
                    user.login().value(),
                    user.password().value(),
                    user.clientId().value()
            );

            UserEntity saved = jpaRepository.save(entity);

            return new User(
                    new Id(saved.getId()),
                    new User.Login(saved.getLogin()),
                    new User.Password(saved.getPassword()),
                    new Id(saved.getClientId())
            );

    }

    @Override
    public Optional<User> findByLogin(User.Login login) {

            return jpaRepository.findByLogin(login.value())
                    .map(e -> new User(
                            new Id(e.getId()),
                            new User.Login(e.getLogin()),
                            new User.Password(e.getPassword()),
                            new Id(e.getClientId())
                    ));
        }

}
