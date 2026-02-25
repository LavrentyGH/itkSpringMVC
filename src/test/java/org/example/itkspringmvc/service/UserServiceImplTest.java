package org.example.itkspringmvc.service;

import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.exceptions.UserNotFoundExceptions;
import org.example.itkspringmvc.mapper.UserMapper;
import org.example.itkspringmvc.model.Users;
import org.example.itkspringmvc.repository.UserRepository;
import org.example.itkspringmvc.service.impl.UserServiceImpl;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OrderService orderService;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private Users user;
    private UserResponseDto userResponseDto;

    @BeforeEach
    void setUp() {
        user = new Users().setId(1L).setName("John").setEmail("igor@yandex.ru");
        userResponseDto = new UserResponseDto().setId(1L).setUsername("John").setEmail("igor@yandex.ru");
    }

    @Test
    void createUser_ShouldSaveAndReturnUser() {
        UserCreateDto createDto = new UserCreateDto();
        createDto.setName("John");
        createDto.setEmail("igor@yandex.ru");

        when(userMapper.userCreateDtoToUser(createDto)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userMapper.userToUserResponseDto(user)).thenReturn(userResponseDto);

        UserResponseDto result = userService.createUser(createDto);

        assertThat(result).isEqualTo(userResponseDto);
        verify(userRepository).save(user);
    }

    @Test
    void getUserWithOrder_ShouldReturnUserWithOrders() {
        Long userId = 1L;
        Pageable pageable = PageRequest.of(0, 10);
        List<OrderResponse> orders = List.of(new OrderResponse().setId(100L));
        Page<OrderResponse> ordersPage = new PageImpl<>(orders, pageable, 1);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(orderService.getAllOrdersByUser(userId, Pageable.ofSize(10))).thenReturn(ordersPage);
        when(userMapper.userToUserResponseDto(user)).thenReturn(userResponseDto);

        UserResponseDto result = userService.getUserWithOrder(userId, pageable);

        assertThat(result).isEqualTo(userResponseDto);
        assertThat(result.getOrders()).containsExactlyElementsOf(orders);
    }

    @Test
    void getUserWithOrder_WhenUserNotFound_ShouldThrowException() {
        Long userId = 999L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getUserWithOrder(userId, PageRequest.of(0, 10)))
                .isInstanceOf(UserNotFoundExceptions.class)
                .hasMessage("User Not Found");
    }

    @Test
    void getUsersWithoutOrder_ShouldReturnPageOfUsers() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Users> usersPage = new PageImpl<>(List.of(user), pageable, 1);
        when(userRepository.findAll(pageable)).thenReturn(usersPage);
        when(userMapper.userToUserResponseDto(user)).thenReturn(userResponseDto);

        Page<UserResponseDto> result = userService.getUsersWithoutOrder(pageable);

        assertThat(result.getContent()).containsExactly(userResponseDto);
    }

    @Test
    void patchUser_ShouldUpdateAndReturnUser() {
        UserPatchDto patchDto = new UserPatchDto();
        patchDto.setId(1L);
        patchDto.setUsername("NewName");
        patchDto.setEmail("new@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userMapper.userToUserResponseDto(user)).thenReturn(userResponseDto);
        // userMapper.userPatchDtoToUser обновляет переданный объект, ничего не возвращая (void в текущей реализации)
        // В текущем коде метод возвращает Users, но мы его не используем. Для теста просто вызовем.
        when(userMapper.userPatchDtoToUser(user, patchDto)).thenReturn(user);

        UserResponseDto result = userService.patchUser(patchDto);

        assertThat(result).isEqualTo(userResponseDto);
        verify(userMapper).userPatchDtoToUser(user, patchDto);
    }

    @Test
    void deleteUser_ShouldDeleteById() {
        Long userId = 1L;
        userService.delete(userId);
        verify(userRepository).deleteById(userId);
    }
}