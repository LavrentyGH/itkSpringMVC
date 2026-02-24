package org.example.itkspringmvc.service;

import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrdersPatchDto;
import org.example.itkspringmvc.model.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {
    OrderResponse create(OrderCreateDto orderCreateDto);

    OrderResponse getOrders(Long id);

    Page<OrderResponse> getAllOrdersByUser(Long userId, Pageable pageable);

    @Nullable OrderResponse patchOrders(OrdersPatchDto ordersPatchDto);

    void delete(Long id);
}
