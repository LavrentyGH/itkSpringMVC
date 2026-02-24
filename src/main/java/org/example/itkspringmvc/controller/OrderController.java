package org.example.itkspringmvc.controller;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrdersPatchDto;
import org.example.itkspringmvc.service.OrderService;
import org.example.itkspringmvc.views.Views;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<OrderResponse> create (@Validated @RequestBody OrderCreateDto orderCreateDto) {
        OrderResponse response = orderService.create(orderCreateDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @JsonView(Views.OrderDetails.class)
    public ResponseEntity<OrderResponse> getByIdWithOrder(@PathVariable Long id) {
        OrderResponse orderResponse = orderService.getOrders(id);
        return ResponseEntity.ok(orderResponse);
    }

    @PatchMapping()
    public ResponseEntity<OrderResponse> update(@Validated @RequestBody OrdersPatchDto ordersPatchDto) {
        return ResponseEntity.ok(orderService.patchOrders(ordersPatchDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.ok().build();
    }
}
