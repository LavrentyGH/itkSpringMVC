package org.example.itkspringmvc.dto.order;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.example.itkspringmvc.model.UserEntity;

@Getter
@Setter
@Accessors(chain = true)
public class OrdersPatchDto {
    private Long id;
    private UserEntity user;
}
