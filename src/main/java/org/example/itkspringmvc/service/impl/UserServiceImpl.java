package org.example.itkspringmvc.service.impl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.exceptions.UserNotFoundExceptions;
import org.example.itkspringmvc.mapper.UserMapper;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.model.Users;
import org.example.itkspringmvc.repository.UserRepository;
import org.example.itkspringmvc.service.OrderService;
import org.example.itkspringmvc.service.UserService;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final OrderService orderService;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponseDto createUser(@Valid @RequestBody UserCreateDto userCreateDto){
        Users user = userMapper.userCreateDtoToUser(userCreateDto);
        userRepository.save(user);
            return userMapper.userToUserResponseDto(user);
    }

    @Override
    public UserResponseDto getUserWithOrder(Long id, Pageable pageable) {
        Users user = getUsersById(id);
        Page<OrderResponse> ordersPage = orderService.getAllOrdersByUser(user.getId(), Pageable.ofSize(10));
        UserResponseDto responseDto = userMapper.userToUserResponseDto(user);
        responseDto.setOrders(ordersPage.getContent());
        return responseDto;
    }

    @Override
    public Page<UserResponseDto> getUsersWithoutOrder(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::userToUserResponseDto);
    }

    @Override
    @Transactional
    public @Nullable UserResponseDto patchUser(UserPatchDto userPatchDto) {
        Users user = getUsersById(userPatchDto.getId());
        userMapper.userPatchDtoToUser(user, userPatchDto);
        return userMapper.userToUserResponseDto(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    private Users getUsersById (Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundExceptions("User Not Found"));
    }
}
