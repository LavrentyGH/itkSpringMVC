package org.example.itkspringmvc.views;

public class Views {
    public interface UserSummary {}
    public interface UserDetails extends UserSummary {}

    public interface OrderSummary {}
    public interface OrderDetails extends OrderSummary {}

    public interface UserWithOrdersView extends Views.UserDetails, Views.OrderSummary {}
}
