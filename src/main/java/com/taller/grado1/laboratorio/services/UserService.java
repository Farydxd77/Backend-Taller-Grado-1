package com.taller.grado1.laboratorio.services;

import java.util.List;

import com.taller.grado1.laboratorio.entites.User;

public interface UserService {

    List<User> findAll();

    User save(User user);

    boolean existsByUsername(String username);
}
