package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.model.Users;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OrderMapperTest {

    private OrderMapper orderMapper;

    @BeforeEach
    void setUp() {
        orderMapper = new OrderMapper();
    }

    @Test
    void orderToOrderResponse_ShouldMapCorrectly() {
        Users user = new Users().setId(1L).setName("John").setEmail("igor@yandex.ru");
        Orders order = new Orders().setId(100L).setUser(user);

        OrderResponse response = orderMapper.orderToOrderResponse(order);

        assertThat(response.getId()).isEqualTo(100L);
        assertThat(response.getUser()).isEqualTo(user);
    }

    @Test
    void userPatchDtoToUser_ShouldMapDtoToNewUser() {
        UserPatchDto dto = new UserPatchDto();
        dto.setUsername("John");
        dto.setEmail("igor@yandex.ru");

        Users user = orderMapper.userPatchDtoToUser(dto);

        assertThat(user.getName()).isEqualTo("John");
        assertThat(user.getEmail()).isEqualTo("igor@yandex.ru");
    }

    @Test
    void userPatchDtoToUser_ShouldIgnoreNullFields() {
        UserPatchDto dto = new UserPatchDto();
        dto.setUsername(null);
        dto.setEmail("igor@yandex.ru");

        Users user = orderMapper.userPatchDtoToUser(dto);

        assertThat(user.getName()).isNull(); // так как маппер создаёт нового пользователя и не устанавливает имя
        assertThat(user.getEmail()).isEqualTo("igor@yandex.ru");
    }

    @Test
    void userPutDtoToUser_ShouldMapCorrectly() {
        UserPutDto dto = new UserPutDto();
        dto.setUsername("John");
        dto.setEmail("igor@yandex.ru");

        Users user = orderMapper.userPutDtoToUser(dto);

        assertThat(user.getName()).isEqualTo("John");
        assertThat(user.getEmail()).isEqualTo("igor@yandex.ru");
    }

    @Test
    void userToUserResponseDto_ShouldMapCorrectly() {
        Users user = new Users().setId(1L).setName("John").setEmail("igor@yandex.ru");

        UserResponseDto dto = orderMapper.userToUserResponseDto(user);

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getUsername()).isEqualTo("John");
        assertThat(dto.getEmail()).isEqualTo("igor@yandex.ru");
    }
}