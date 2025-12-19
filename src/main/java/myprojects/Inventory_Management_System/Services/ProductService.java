package myprojects.Inventory_Management_System.Services;

import myprojects.Inventory_Management_System.Entities.Product;
import myprojects.Inventory_Management_System.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public void saveProduct(Product product){
         productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    public List<Product> getProductByName(String keyword){
        return productRepository.findByProductNameContainingIgnoreCase(keyword);
    }
}
