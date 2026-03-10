package org.example.itkspringmvc.dto.order;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.itkspringmvc.model.UserEntity;

@Getter
@Setter
public class OrderCreateDto {
    @NotNull
    private UserEntity userEntity;
}
