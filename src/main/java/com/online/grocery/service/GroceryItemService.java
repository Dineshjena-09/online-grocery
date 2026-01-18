package com.online.grocery.service;

import com.online.grocery.entity.GroceryItem;
import java.util.List;

public interface GroceryItemService {

    GroceryItem createGroceryItem(GroceryItem groceryItem);

    GroceryItem getGroceryItemById(Long id);

    List<GroceryItem> getAllGroceryItems();

    GroceryItem updateGroceryItem(Long id, GroceryItem groceryItem);

    void deleteGroceryItem(Long id);

    //GroceryItem create(GroceryItem item);
}
