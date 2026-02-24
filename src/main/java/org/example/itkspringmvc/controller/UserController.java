package org.example.itkspringmvc.controller;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.dto.order.OrderCreateDto;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.user.UserCreateDto;
import org.example.itkspringmvc.dto.user.UserResponseDto;
import org.example.itkspringmvc.dto.user.UserPatchDto;
import org.example.itkspringmvc.service.UserService;
import org.example.itkspringmvc.views.Views;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserResponseDto> create(@Validated @RequestBody UserCreateDto userCreateDto ) {
        UserResponseDto user = userService.createUser(userCreateDto);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}")
    @JsonView(Views.UserWithOrdersView.class)
    public ResponseEntity<UserResponseDto> getByIdWithOrder(@PathVariable Long id, @PageableDefault(size = 10) Pageable pageable) {
        UserResponseDto user = userService.getUserWithOrder(id, pageable);
        return ResponseEntity.ok(user);
    }
    @GetMapping("/users")
    @JsonView(Views.UserSummary.class)
    public ResponseEntity<Page<UserResponseDto>> getAll(@PageableDefault(size = 10, sort = "name") Pageable pageable) {
        Page<UserResponseDto> usersDto = userService.getUsersWithoutOrder(pageable);
        return ResponseEntity.ok(usersDto);
    }
    @PatchMapping()
    public ResponseEntity<UserResponseDto> update(@Validated @RequestBody UserPatchDto userDto) {
        return ResponseEntity.ok(userService.patchUser(userDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok().build();
    }
}
