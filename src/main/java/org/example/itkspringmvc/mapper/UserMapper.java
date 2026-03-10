package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity userCreateDtoToUser(UserCreateDto userCreateDto) {
        return new UserEntity()
                .setName(userCreateDto.getName())
                .setEmail(userCreateDto.getEmail());
    }

    public UserEntity userPatchDtoToUser(UserEntity user, UserPatchDto dto) {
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
