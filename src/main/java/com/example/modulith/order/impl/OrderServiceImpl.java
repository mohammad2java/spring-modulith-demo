package com.example.modulith.order.impl;

import com.example.modulith.inventory.InventoryService;
import com.example.modulith.order.OrderService;
import com.example.modulith.order.dto.OrderRequest;
import com.example.modulith.order.dto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final InventoryService InventoryService;

    @Override
    public OrderResponse bookOrder(OrderRequest request) {
        boolean banana = InventoryService.doesExist(request.item(), request.count());
        if(banana) {
            return new OrderResponse(UUID.randomUUID().toString(),201);
        }
        return new OrderResponse(UUID.randomUUID().toString(),404);
    }
}
