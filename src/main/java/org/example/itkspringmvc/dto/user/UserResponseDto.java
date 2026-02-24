package org.example.itkspringmvc.dto.user;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.example.itkspringmvc.dto.order.OrderResponse;
import org.example.itkspringmvc.dto.order.OrderResponseForUser;
import org.example.itkspringmvc.views.Views;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class UserResponseDto {
    @JsonView(Views.UserSummary.class)
    private Long id;
    @JsonView(Views.UserSummary.class)
    private String username;
    @JsonView(Views.UserDetails.class)
    private String email;
    @JsonView({Views.UserDetails.class, Views.OrderSummary.class})
    private List<OrderResponse> orders;
}
