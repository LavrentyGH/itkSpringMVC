package org.example.itkspringmvc.dto.user;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class UserPutDto {
    private Long id;
    private String username;
    @Email(message = "Invalid email format")
    private String email;
}
