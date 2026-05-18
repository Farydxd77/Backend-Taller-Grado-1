package com.taller.grado1.laboratorio.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.taller.grado1.laboratorio.entites.Rol;

public interface RoleRepository extends CrudRepository<Rol, Long> {

    Optional<Rol> findByName(String name);
}
