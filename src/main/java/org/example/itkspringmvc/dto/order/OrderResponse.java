package org.example.itkspringmvc.dto.order;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.example.itkspringmvc.model.UserEntity;
import org.example.itkspringmvc.views.Views;

@Getter
@Setter
@Accessors(chain = true)
public class OrderResponse {
    @JsonView(Views.OrderSummary.class)
    private Long id;
    @JsonView(Views.OrderDetails.class)
    private UserEntity user;
}
