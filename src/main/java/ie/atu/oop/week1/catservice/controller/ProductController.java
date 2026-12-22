package ie.atu.oop.week1.catservice.controller;

import ie.atu.oop.week1.catservice.dto.CreateProductRequest;
import ie.atu.oop.week1.catservice.model.Product;
import ie.atu.oop.week1.catservice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
private final ProductService productService;


public ProductController(ProductService productService) {
    this.productService = productService;
}

@GetMapping
public List<Product> getAll() {
    return productService.getAll();
    }
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getByID(id);
    }

    @GetMapping("/min-price")
    public List<Product> getByMinimumPrice(@RequestParam("price") BigDecimal price) {
        return productService.getByMinimumPrice(price);
    }

    @GetMapping("/by-category")
    public List<Product> getByCategory(@RequestParam("name") String categoryName) {
        return productService.getByCategoryName(categoryName);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

}
