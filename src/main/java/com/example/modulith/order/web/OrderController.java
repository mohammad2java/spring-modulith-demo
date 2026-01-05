package com.example.modulith.order.web;

import com.example.modulith.order.OrderService;
import com.example.modulith.order.dto.OrderRequest;
import com.example.modulith.order.dto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping(value = "/book")
    public ResponseEntity<OrderResponse> bookOrder(@RequestBody OrderRequest request) {
        OrderResponse orderResponse = orderService.bookOrder(request);
       return ResponseEntity.ok(orderResponse);
    }

}
