package com.online.grocery.controller;

import com.online.grocery.entity.GroceryItem;
import com.online.grocery.service.GroceryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class GroceryItemController {

    @Autowired
    private GroceryItemService groceryItemService;

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) {
        return groceryItemService.createGroceryItem(item);
    }

    @GetMapping
    public List<GroceryItem> getAll() {
        return groceryItemService.getAllGroceryItems();
    }
}

