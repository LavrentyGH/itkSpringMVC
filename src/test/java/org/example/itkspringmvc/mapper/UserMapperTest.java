package org.example.itkspringmvc.mapper;

import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserPutDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.model.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {

    private UserMapper userMapper;

    @BeforeEach
    void setUp() {
        userMapper = new UserMapper();
    }

    @Test
    void userCreateDtoToUser_ShouldMapCorrectly() {
        UserCreateDto dto = new UserCreateDto();
        dto.setName("John");
        dto.setEmail("igor@yandex.ru");

        UserEntity user = userMapper.userCreateDtoToUser(dto);

        assertThat(user.getName()).isEqualTo("John");
        assertThat(user.getEmail()).isEqualTo("igor@yandex.ru");
    }

    @Test
    void userPatchDtoToUser_ShouldUpdateExistingUser() {
        UserEntity user = new UserEntity().setName("Old").setEmail("old@example.com");
        UserPatchDto dto = new UserPatchDto();
        dto.setUsername("New");
        dto.setEmail("new@example.com");

        UserEntity updated = userMapper.userPatchDtoToUser(user, dto);

        assertThat(updated.getName()).isEqualTo("New");
        assertThat(updated.getEmail()).isEqualTo("new@example.com");
    }

    @Test
    void userPatchDtoToUser_ShouldNotChangeNullFields() {
        UserEntity user = new UserEntity().setName("Old").setEmail("old@example.com");
        UserPatchDto dto = new UserPatchDto();
        dto.setUsername(null);
        dto.setEmail("new@example.com");

        userMapper.userPatchDtoToUser(user, dto);

        assertThat(user.getName()).isEqualTo("Old");
        assertThat(user.getEmail()).isEqualTo("new@example.com");
    }

    @Test
    void userPutDtoToUser_ShouldMapCorrectly() {
        UserPutDto dto = new UserPutDto();
        dto.setUsername("John");
        dto.setEmail("igor@yandex.ru");

        UserEntity user = userMapper.userPutDtoToUser(dto);

        assertThat(user.getName()).isEqualTo("John");
        assertThat(user.getEmail()).isEqualTo("igor@yandex.ru");
    }

    @Test
    void userToUserResponseDto_ShouldMapCorrectly() {
        UserEntity user = new UserEntity().setId(1L).setName("John").setEmail("igor@yandex.ru");

        UserResponseDto dto = userMapper.userToUserResponseDto(user);

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getUsername()).isEqualTo("John");
        assertThat(dto.getEmail()).isEqualTo("igor@yandex.ru");
    }
}