package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.Orders;
import org.example.itkspringmvc.model.UserEntity;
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

    public UserEntity userPatchDtoToUser(UserPatchDto dto) {
        UserEntity user = new UserEntity();
        if (dto.getUsername() != null) user.setName(dto.getUsername());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        return user;
    }

    public UserEntity userPutDtoToUser(UserPutDto userPutDto) {
        return new UserEntity()
                .setName(userPutDto.getUsername())
                .setEmail(userPutDto.getEmail());
    }

    public UserResponseDto userToUserResponseDto(UserEntity user) {
        return new UserResponseDto()
                .setId(user.getId())
                .setUsername(user.getName())
                .setEmail(user.getEmail());
    }
}
