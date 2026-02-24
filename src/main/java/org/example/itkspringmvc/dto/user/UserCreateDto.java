package org.example.itkspringmvc.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class UserCreateDto {
    @NotNull(message = "Name is required")
    private String name;
    @Email(message = "Invalid email format")
    private String email;
}
