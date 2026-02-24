package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrderResponseForUser;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.model.Users;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    public OrderResponse orderToOrderResponse(Orders order) {
        return new OrderResponse()
                .setId(order.getId())
                .setUser(order.getUser());
    }

//    public OrderResponseForUser orderToOrderResponseForUser(Orders order) {
//        return new OrderResponseForUser()
//                .setId(order.getId());
//    }

    public Users userPatchDtoToUser(UserPatchDto dto) {
        Users user = new Users();
        if (dto.getUsername() != null) user.setName(dto.getUsername());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        return user;
    }

    public Users userPutDtoToUser(UserPutDto userPutDto) {
        return new Users()
                .setName(userPutDto.getUsername())
                .setEmail(userPutDto.getEmail());
    }

    public UserResponseDto userToUserResponseDto(Users user) {
        return new UserResponseDto()
                .setId(user.getId())
                .setUsername(user.getName())
                .setEmail(user.getEmail());
    }
}
