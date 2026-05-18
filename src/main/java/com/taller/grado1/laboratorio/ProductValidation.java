package com.taller.grado1.laboratorio;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.taller.grado1.laboratorio.entites.Product;

@Component
public class ProductValidation implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Product.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Product product = (Product) target;
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", null, "el nombre es requerido pe papito");
        // ValidationUtils.rejectIfEmptyOrWhitespace(errors, "description",
        // "NotBlank.product.description");

        if (product.getDescription() == null || product.getDescription().isBlank()) {
            errors.rejectValue("description", null, "description pe requerida");
        }

        if (product.getPrice() == null || product.getPrice() < 500) {
            errors.rejectValue("price", "NotBlank.product.price", null, "oe imbecil el precio pe");
        } else if (product.getPrice() < 500) {
            errors.rejectValue("price", "NotBlank.product.price",
                    "Min.product.Price = es valor es menor que 500");
        }

    }

}
