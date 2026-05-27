package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepository;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    private final FoodItemRepository foodItemRepository;

    public FoodItemController(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    @GetMapping
    public List<FoodItems> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    @PostMapping
    public FoodItems createFoodItem(@RequestBody FoodItems foodItem) {
        return foodItemRepository.save(foodItem);
    }

    @GetMapping("/{id}")
    public FoodItems getFoodItemById(@PathVariable Long id) {
        return foodItemRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable Long id,
                                    @RequestBody FoodItems foodItemDetails) {

        FoodItems foodItem = foodItemRepository.findById(id).orElse(null);

        if (foodItem != null) {
            foodItem.setName(foodItemDetails.getName());
            foodItem.setPrice(foodItemDetails.getPrice());
            return foodItemRepository.save(foodItem);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable Long id) {
        foodItemRepository.deleteById(id);
    }
}


/*
package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepository;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController
{
    private final FoodItemRepository foodItemRepository;

    public FoodItemController(FoodItemRepository foodItemRepository)
    {
        this.foodItemRepository = foodItemRepository;
    }

    @GetMapping
    public List<FoodItems> getAllFoodItems()
    {
        return foodItemRepository.findAll();
    }

    @PostMapping
    public FoodItems createFoodItem(FoodItems foodItem)
    {
        return foodItem.save(foodItem);
    }

    @GetMapping("/{id}")
    public FoodItems getFoodItemById(int id)
    {
        return foodItemRepository.findById((long) id).orElse(null);
    }

    @PutMapping("/{id}")
    public FoodItems updateFoodItem(int id, FoodItems foodItemDetails)
    {
        FoodItems foodItem = foodItemRepository.findById((long) id).orElse(null);
        if(foodItem != null)
        {
            foodItem.setName(foodItemDetails.getName());
            foodItem.setPrice(foodItemDetails.getName());
            return foodItemRepository.save(foodItem);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(int it)
    {
        foodItemRepository.deleteById((long) id);
    }
}
*/