package com.asustec.gestionvente.services;

import com.asustec.gestionvente.model.Users;
import com.asustec.gestionvente.repositories.UsersRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    private final UsersRepository repo;
    private final PasswordEncoder encoder;

    public UsersService(UsersRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public boolean verifyUsers(String login, String password) {
        Users user = repo.findByLogin(login);
        if (user == null) return false;
        return encoder.matches(password, user.getPass());
    }
}
