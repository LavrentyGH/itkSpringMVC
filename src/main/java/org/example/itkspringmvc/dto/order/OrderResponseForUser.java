package org.example.itkspringmvc.dto.order;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class OrderResponseForUser {
    Long orderId;
}
