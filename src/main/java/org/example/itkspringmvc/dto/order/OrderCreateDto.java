package org.example.itkspringmvc.dto.order;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import org.example.itkspringmvc.model.Users;

@Getter
public class OrderCreateDto {
    @NotNull
    private Users users;
}
