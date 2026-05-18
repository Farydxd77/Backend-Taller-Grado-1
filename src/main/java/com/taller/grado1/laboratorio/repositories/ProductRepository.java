package com.taller.grado1.laboratorio.repositories;

import org.springframework.data.repository.CrudRepository;

import com.taller.grado1.laboratorio.entites.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}