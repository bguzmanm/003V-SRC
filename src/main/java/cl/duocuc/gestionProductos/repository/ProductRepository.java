package cl.duocuc.gestionProductos.repository;

import cl.duocuc.gestionProductos.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(new Product(1, "Producto A", 10.0, 100));
        products.add(new Product(2, "Producto B", 20.0, 50));
    }

    public List<Product> findAll() {
        return products;
    }

    public Product findById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public Product findByName(String name) {
        return products.stream().filter(p -> p.getName().equals(name)).findFirst().orElse(null);
    }

    public Product create(Product product) {
        products.add(product);
        return product;
    }

    public Product update(int id, Product product) {
        Product found = findById(id);
        if (found != null) {
            found.setName(product.getName());
            found.setPrice(product.getPrice());
            found.setStock(product.getStock());
        }
        return found;
    }

    public void delete(String name) {
        products.removeIf(p -> p.getName().equals(name));
    }

}
