package com.AppliBanque.Appli.domain.port;

import com.AppliBanque.Appli.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByLogin(User.Login login);
}
