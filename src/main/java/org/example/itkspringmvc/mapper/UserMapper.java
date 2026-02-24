package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.Users;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public Users userCreateDtoToUser(UserCreateDto userCreateDto) {
        return new Users()
                .setName(userCreateDto.getName())
                .setEmail(userCreateDto.getEmail());
    }

    public Users userPatchDtoToUser(Users user, UserPatchDto dto) {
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
