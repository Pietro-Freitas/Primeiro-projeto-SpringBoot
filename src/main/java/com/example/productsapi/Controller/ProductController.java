package com.example.productsapi.Controller;

import com.example.productsapi.model.Product;
import com.example.productsapi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@RestController
@RequestMapping("Products")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product){
        System.out.println("Product recive: " + product);

        String id = UUID.randomUUID().toString();
        product.setId(id);

        productRepository.save(product);
        return product;
    }

    @GetMapping("{id}")
    public Product obtainPerId(@PathVariable("id") String id){
        //Optional<Product> product = ProductRepository.findById(id);
        //return product.isPresent() ? product.get() : null;
        return productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable("id") String id){
        productRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public void updateProduct(@PathVariable("id") String id, @RequestBody Product product){
        System.out.println("Chegou no PUT!");
        product.setId(id);
        productRepository.save(product);
    }

    @GetMapping
    public List<Product> find(@RequestParam("name") String name){
        return productRepository.findByName(name);
    }
}