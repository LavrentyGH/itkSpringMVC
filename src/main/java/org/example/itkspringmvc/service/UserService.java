package org.example.itkspringmvc.service;

import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    UserResponseDto createUser(UserCreateDto userCreateDto);

    UserResponseDto getUserWithOrder(Long id, Pageable pageable);

    Page<UserResponseDto> getUsersWithoutOrder(Pageable pageable);

    UserResponseDto patchUser(UserPatchDto userPatchDto);

    void delete(Long id);
}
