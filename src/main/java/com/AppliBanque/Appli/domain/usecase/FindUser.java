package com.AppliBanque.Appli.domain.usecase;

import com.AppliBanque.Appli.domain.model.User;
import com.AppliBanque.Appli.domain.port.UserRepository;

import java.util.Optional;

public class FindUser {
    private final UserRepository userRepository;

    public FindUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByLogin(User.Login login) {
        return userRepository.findByLogin(login);
    }
}