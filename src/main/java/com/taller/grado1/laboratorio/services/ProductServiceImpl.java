package com.taller.grado1.laboratorio.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import com.taller.grado1.laboratorio.entites.Product;
import com.taller.grado1.laboratorio.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
        return (List<Product>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    @Override
    public Product save(Product product) {
        return repository.save(product);
    }

    @Override
    @Transactional
    public Optional<Product> update(Long id, Product product) {
        Optional<Product> productOptional = repository.findById(id);
        if (productOptional.isPresent()) {
            Product prodDB = productOptional.orElseThrow();
            prodDB.setName(product.getName());
            prodDB.setDescription(product.getDescription());
            prodDB.setPrice(product.getPrice());
            return Optional.of(repository.save(prodDB));
        }
        return productOptional;
    }

    @Transactional
    @Override
    public Optional<Product> delete(@PathVariable Long id) {
        Optional<Product> productOptional = repository.findById(id);
        productOptional.ifPresent(prodDB -> {
            repository.delete(prodDB);
        });
        return productOptional;
    }

}
