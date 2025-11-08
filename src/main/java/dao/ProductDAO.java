package dao;

import java.util.List;
import model.Product;

public interface ProductDAO {
    boolean addProduct(Product product);
    Product getProductById(int id);
    List<Product> getAllProducts();
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
}
