package org.example.itkspringmvc.controller;

import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.exceptions.UserNotFoundExceptions;
import org.example.itkspringmvc.security.JWTUtils;
import org.example.itkspringmvc.security.OurUserDetailedService;
import org.example.itkspringmvc.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private JWTUtils jwtUtils;

    @MockitoBean
    private OurUserDetailedService ourUserDetailedService;

    @MockitoBean
    private UserService userService;

    @Test
    void createUser_ShouldReturnCreatedUser() throws Exception {
        UserCreateDto createDto = new UserCreateDto();
        createDto.setName("igor");
        createDto.setEmail("igor@yandex.ru");

        UserResponseDto responseDto = new UserResponseDto()
                .setId(1L)
                .setUsername("igor")
                .setEmail("igor@yandex.ru");

        when(userService.createUser(any(UserCreateDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("igor"))
                .andExpect(jsonPath("$.email").value("igor@yandex.ru"))
                .andExpect(jsonPath("$.orders").doesNotExist()); // orders не должен присутствовать
    }

    @Test
    void createUser_WithInvalidEmail_ShouldReturnValidationError() throws Exception {
        UserCreateDto createDto = new UserCreateDto();
        createDto.setName("igor");
        createDto.setEmail("invalid-email");

        mockMvc.perform(post("/api/v1/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").value("Invalid email format"));
    }

    @Test
    void getUserByIdWithOrder_ShouldApplyUserWithOrdersView() throws Exception {
        Long userId = 1L;
        UserResponseDto responseDto = new UserResponseDto()
                .setId(userId)
                .setUsername("igor")
                .setEmail("igor@yandex.ru")
                .setOrders(List.of()); // пустой список для упрощения

        when(userService.getUserWithOrder(eq(userId), any(Pageable.class))).thenReturn(responseDto);

        mockMvc.perform(get("/api/v1/users/{id}", userId)
                        .param("page", "0")
                        .param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("igor"))
                .andExpect(jsonPath("$.email").value("igor@yandex.ru"))
                .andExpect(jsonPath("$.orders").isArray()); // orders включён, т.к. View включает UserDetails/OrderSummary
    }

    @Test
    void getAllUsers_ShouldApplyUserSummaryView() throws Exception {
        Pageable pageable = PageRequest.of(0, 10);
        UserResponseDto user1 = new UserResponseDto().setId(1L).setUsername("John").setEmail("igor@yandex.ru");
        UserResponseDto user2 = new UserResponseDto().setId(2L).setUsername("Jane").setEmail("jane@example.com");
        PageImpl<UserResponseDto> page = new PageImpl<>(List.of(user1, user2), pageable, 2);

        when(userService.getUsersWithoutOrder(any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/api/v1/users/users")
                        .param("page", "0")
                        .param("size", "10")
                        .param("sort", "name,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].username").value("John"))
                .andExpect(jsonPath("$.content[0].email").doesNotExist()) // email не входит в UserSummary
                .andExpect(jsonPath("$.content[0].orders").doesNotExist())
                .andExpect(jsonPath("$.content[1].id").value(2))
                .andExpect(jsonPath("$.content[1].username").value("Jane"))
                .andExpect(jsonPath("$.content[1].email").doesNotExist());
    }

    @Test
    void updateUser_ShouldReturnUpdatedUser() throws Exception {
        UserPatchDto patchDto = new UserPatchDto();
        patchDto.setId(1L);
        patchDto.setUsername("Updated Name");
        patchDto.setEmail("updated@example.com");

        UserResponseDto responseDto = new UserResponseDto()
                .setId(1L)
                .setUsername("Updated Name")
                .setEmail("updated@example.com");

        when(userService.patchUser(any(UserPatchDto.class))).thenReturn(responseDto);

        mockMvc.perform(patch("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patchDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Updated Name"))
                .andExpect(jsonPath("$.email").value("updated@example.com"));
    }

    @Test
    void deleteUser_ShouldReturnOk() throws Exception {
        mockMvc.perform(delete("/api/v1/users/{id}", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void getUserById_WhenUserNotFound_ShouldReturnErrorMessage() throws Exception {
        Long userId = 999L;
        when(userService.getUserWithOrder(eq(userId), any(Pageable.class)))
                .thenThrow(new UserNotFoundExceptions("User Not Found"));

        mockMvc.perform(get("/api/v1/users/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value("User Not Found"));
    }
}