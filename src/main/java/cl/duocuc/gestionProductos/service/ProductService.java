package cl.duocuc.gestionProductos.service;

import cl.duocuc.gestionProductos.model.Product;
import cl.duocuc.gestionProductos.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepository repository;

    public ProductService(ProductRepository productRepository) {
        this.repository = productRepository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(int id) {
        return repository.findById(id);
    }

    public Product findByName(String name) {
        return repository.findByName(name);
    }

    public Product update(int id, Product product) {
        return repository.update(id, product);
    }

    public Product create(Product product) {
        return repository.create(product);
    }

    public void delete(String name) {
        repository.delete(name);
    }
}
