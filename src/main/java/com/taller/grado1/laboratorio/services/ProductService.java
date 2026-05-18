package com.taller.grado1.laboratorio.services;

import java.util.List;
import java.util.Optional;

import com.taller.grado1.laboratorio.entites.Product;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    Optional<Product> update(Long id, Product product);

    Optional<Product> delete(Long id);

}
