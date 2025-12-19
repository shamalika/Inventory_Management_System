package myprojects.Inventory_Management_System.Controllers;

import myprojects.Inventory_Management_System.Entities.Product;
import myprojects.Inventory_Management_System.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/products")
@CrossOrigin(originPatterns = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public String addProduct(Product product){
        productService.saveProduct(product);
        return "Product Added Successfully ";
    }
    @GetMapping
    public Product getProductById(Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/all")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @DeleteMapping
    public String deleteProductById(Long id){
        productService.deleteProduct(id);
        return "Product Deleted Successfully";
    }
}
