package com.ecommerce.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.backend.model.product;
import com.ecommerce.backend.repository.productRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class productController {
    
    private final productRepository repository;

    public productController(productRepository repository) {
        this.repository = repository;
    }

    // Obtener una lista de todos los productos
    @GetMapping
    public List<product> listar() {
        return repository.findAll();
    }

    @PostMapping
    public product guardar(@RequestBody product producto) {
        return repository.save(producto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
    
    // Agregar metodo para actualizar

}
