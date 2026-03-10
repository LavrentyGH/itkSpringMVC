package org.example.itkspringmvc.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrdersPatchDto;
import org.example.itkspringmvc.exceptions.OrderNotFoundExceptions;
import org.example.itkspringmvc.mapper.OrderMapper;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.repository.OrderRepository;
import org.example.itkspringmvc.service.OrderService;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse create(OrderCreateDto orderCreateDto) {
        Orders order = new Orders().setUser(orderCreateDto.getUserEntity());
        orderRepository.save(order);
        return orderMapper.orderToOrderResponse(order);
    }

    @Override
    public OrderResponse getOrders(Long id) {
        Orders order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundExceptions("Order not found"));
        return orderMapper.orderToOrderResponse(order);
    }

    @Override
    public Page<OrderResponse> getAllOrdersByUser(Long userId, Pageable pageable) {
         Page<Orders> ordersPage = orderRepository.findAllByUserId(userId, pageable);
        return ordersPage.map(orderMapper::orderToOrderResponse);
    }

    @Override
    @Transactional
    public @Nullable OrderResponse patchOrders(OrdersPatchDto ordersPatchDto) {
        Orders order = orderRepository.findById(ordersPatchDto.getId()).orElseThrow(() -> new OrderNotFoundExceptions("Order not found"));
        order.setUser(ordersPatchDto.getUser());
        orderRepository.save(order);
        return orderMapper.orderToOrderResponse(order);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
