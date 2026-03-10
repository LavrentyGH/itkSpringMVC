package org.example.itkspringmvc.controller;

import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrdersPatchDto;
import org.example.itkspringmvc.exceptions.OrderNotFoundExceptions;
import org.example.itkspringmvc.model.UserEntity;
import org.example.itkspringmvc.security.JWTUtils;
import org.example.itkspringmvc.security.OurUserDetailedService;
import org.example.itkspringmvc.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private JWTUtils jwtUtils;

    @MockitoBean
    private OurUserDetailedService ourUserDetailedService;

    @MockitoBean
    private OrderService orderService;

    @Test
    void createOrder_ShouldReturnCreatedOrder() throws Exception {
        UserEntity user = new UserEntity().setId(1L).setName("John").setEmail("igor@yandex.ru");
        OrderCreateDto createDto = new OrderCreateDto();

        createDto.setUserEntity(user);

        OrderResponse response = new OrderResponse()
                .setId(100L)
                .setUser(user);

        when(orderService.create(any(OrderCreateDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/orders/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.name").value("John"))
                .andExpect(jsonPath("$.user.email").value("igor@yandex.ru"));
    }

    @Test
    void getOrderById_ShouldApplyOrderDetailsView() throws Exception {
        Long orderId = 200L;
        UserEntity user = new UserEntity().setId(1L).setName("John").setEmail("igor@yandex.ru");
        OrderResponse response = new OrderResponse()
                .setId(orderId)
                .setUser(user);

        when(orderService.getOrders(orderId)).thenReturn(response);

        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(orderId))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.name").value("John"))
                .andExpect(jsonPath("$.user.email").value("igor@yandex.ru"));
    }

    @Test
    void updateOrder_ShouldReturnUpdatedOrder() throws Exception {
        UserEntity user = new UserEntity().setId(1L).setName("John").setEmail("igor@yandex.ru");
        OrdersPatchDto patchDto = new OrdersPatchDto();
        patchDto.setId(300L);
        patchDto.setUser(user);

        OrderResponse response = new OrderResponse()
                .setId(300L)
                .setUser(user);

        when(orderService.patchOrders(any(OrdersPatchDto.class))).thenReturn(response);

        mockMvc.perform(patch("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patchDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.user.id").value(1));
    }

    @Test
    void deleteOrder_ShouldReturnOk() throws Exception {
        mockMvc.perform(delete("/api/v1/orders/{id}", 400L))
                .andExpect(status().isOk());
    }

    @Test
    void getOrderById_WhenOrderNotFound_ShouldReturnErrorMessage() throws Exception {
        Long orderId = 999L;
        when(orderService.getOrders(orderId)).thenThrow(new OrderNotFoundExceptions("Order not found"));

        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value("Order not found"));
    }
}