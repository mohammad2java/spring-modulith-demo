package com.example.modulith.inventory.impl;

import com.example.modulith.inventory.InventoryService;
import org.springframework.stereotype.Component;

@Component
public class InventoryServiceImpl implements InventoryService {
    @Override
    public boolean doesExist(String item, int count) {
        // fake code
        if ("banana".equals(item)) {
            return true ;
        }
        return false;
    }
}
