
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/product")
public class ProductSearch {

    @GetMapping("/search")
    public String searchProduct(@RequestParam String name) {
        return "Product Name: " + name;
    }
}
