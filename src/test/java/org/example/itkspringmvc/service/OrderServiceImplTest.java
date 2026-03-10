package org.example.itkspringmvc.service;

import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrdersPatchDto;
import org.example.itkspringmvc.exceptions.OrderNotFoundExceptions;
import org.example.itkspringmvc.mapper.OrderMapper;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.model.UserEntity;
import org.example.itkspringmvc.repository.OrderRepository;
import org.example.itkspringmvc.repository.UserRepository;
import org.example.itkspringmvc.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderServiceImpl orderService;

    private UserEntity user;
    private Orders order;
    private OrderResponse orderResponse;

    @BeforeEach
    void setUp() {
        user = new UserEntity().setId(1L).setName("John").setEmail("igor@yandex.ru");
        order = new Orders().setId(100L).setUser(user);
        orderResponse = new OrderResponse().setId(100L).setUser(user);
    }

    @Test
    void createOrder_ShouldSaveAndReturnOrder() {
        OrderCreateDto createDto = new OrderCreateDto();
        createDto.setUserEntity(user);

        Orders newOrder = new Orders().setUser(user);
        when(orderRepository.save(any(Orders.class))).thenReturn(order);
        when(orderMapper.orderToOrderResponse(any(Orders.class))).thenReturn(orderResponse);

        OrderResponse result = orderService.create(createDto);

        assertThat(result).isEqualTo(orderResponse);
        verify(orderRepository).save(any(Orders.class));
    }

    @Test
    void getOrders_ShouldReturnOrder() {
        Long orderId = 100L;
        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(orderMapper.orderToOrderResponse(order)).thenReturn(orderResponse);

        OrderResponse result = orderService.getOrders(orderId);

        assertThat(result).isEqualTo(orderResponse);
    }

    @Test
    void getOrders_WhenNotFound_ShouldThrowException() {
        Long orderId = 999L;
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.getOrders(orderId))
                .isInstanceOf(OrderNotFoundExceptions.class)
                .hasMessage("Order not found");
    }

    @Test
    void getAllOrdersByUser_ShouldReturnPage() {
        Long userId = 1L;
        Pageable pageable = PageRequest.of(0, 5);
        Page<Orders> ordersPage = new PageImpl<>(List.of(order), pageable, 1);
        when(orderRepository.findAllByUserId(userId, pageable)).thenReturn(ordersPage);
        when(orderMapper.orderToOrderResponse(order)).thenReturn(orderResponse);

        Page<OrderResponse> result = orderService.getAllOrdersByUser(userId, pageable);

        assertThat(result.getContent()).containsExactly(orderResponse);
    }

    @Test
    void patchOrders_ShouldUpdateAndReturnOrder() {
        OrdersPatchDto patchDto = new OrdersPatchDto();
        patchDto.setId(100L);
        patchDto.setUser(user);

        when(orderRepository.findById(100L)).thenReturn(Optional.of(order));
        when(orderRepository.save(order)).thenReturn(order);
        when(orderMapper.orderToOrderResponse(order)).thenReturn(orderResponse);

        OrderResponse result = orderService.patchOrders(patchDto);

        assertThat(result).isEqualTo(orderResponse);
        verify(orderRepository).save(order);
    }

    @Test
    void deleteOrder_ShouldDeleteById() {
        Long orderId = 100L;
        orderService.delete(orderId);
        verify(orderRepository).deleteById(orderId);
    }
}