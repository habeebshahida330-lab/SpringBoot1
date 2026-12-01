
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public String getAllProducts() {
        return "Displaying all products";
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @PostMapping
    public String addProduct(@RequestBody Product product) {
        return "Product added successfully: "
                + product.getProductName();
    }

    @PutMapping("/{id}")
    public String updateProduct(
            @PathVariable int id,
            @RequestBody Product product) {

        return "Product updated successfully. ID: " + id
                + ", Name: " + product.getProductName()
                + ", Category: " + product.getCategory()
                + ", Price: " + product.getPrice();
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product deleted successfully. ID: " + id;
    }
}
