package com.asustec.gestionvente.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.asustec.gestionvente.model.Users;


@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {

    // Cette méthode est automatiquement implémentée par Spring Data JPA
    Users findByLogin(String login);
}
