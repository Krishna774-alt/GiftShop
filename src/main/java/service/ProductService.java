package service;

import model.Product;
import java.util.List;

public interface ProductService {
    boolean addProduct(Product product);
    Product getProductById(int id);
    List<Product> getAllProducts();
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
}

