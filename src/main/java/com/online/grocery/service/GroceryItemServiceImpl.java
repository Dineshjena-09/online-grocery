package com.online.grocery.service;



import com.online.grocery.entity.GroceryItem;
import com.online.grocery.repository.GroceryItemRepository;
import com.online.grocery.service.GroceryItemService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroceryItemServiceImpl implements GroceryItemService {

    @Autowired
    private GroceryItemRepository groceryItemRepository;

    @Override
    public GroceryItem createGroceryItem(GroceryItem groceryItem) {
        return groceryItemRepository.save(groceryItem);
    }

    @Override
    public GroceryItem getGroceryItemById(Long id) {
        return groceryItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grocery Item not found"));
    }

    @Override
    public List<GroceryItem> getAllGroceryItems() {
        return groceryItemRepository.findAll();
    }

    @Override
    public GroceryItem updateGroceryItem(Long id, GroceryItem groceryItem) {
        GroceryItem existing = getGroceryItemById(id);
        existing.setName(groceryItem.getName());
        existing.setCategory(groceryItem.getCategory());
        existing.setPrice(groceryItem.getPrice());
        existing.setQuantity(groceryItem.getQuantity());
        return groceryItemRepository.save(existing);
    }

    @Override
    public void deleteGroceryItem(Long id) {
        groceryItemRepository.deleteById(id);
    }

}

