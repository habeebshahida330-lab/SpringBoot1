
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/foods")
public class FoodController {

    @GetMapping
    public String getAllFoods() {
        return "Displaying all food items";
    }

    @GetMapping("/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    @GetMapping("/category")
    public String getFoodByCategory(
            @RequestParam String category) {

        return "Food Category: " + category;
    }

    @PostMapping
    public String addFood(@RequestBody Food food) {
        return "Food added successfully: "
                + food.getFoodName();
    }

    @PutMapping("/{id}")
    public String updateFood(
            @PathVariable int id,
            @RequestBody Food food) {

        return "Food updated successfully. ID: " + id
                + ", Name: " + food.getFoodName()
                + ", Category: " + food.getCategory()
                + ", Price: " + food.getPrice();
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food deleted successfully. ID: " + id;
    }
}
