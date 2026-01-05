package com.example.modulith.order;

import com.example.modulith.order.dto.OrderRequest;
import com.example.modulith.order.dto.OrderResponse;

public interface OrderService {
    public OrderResponse bookOrder(OrderRequest request);
}
