package com.taller.grado1.laboratorio.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.taller.grado1.laboratorio.entites.User;

public interface UserRepository extends CrudRepository<User, Long> {

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);
}
