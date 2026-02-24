package org.example.itkspringmvc.exceptions;

public class OrderNotFoundExceptions extends RuntimeException {
    public OrderNotFoundExceptions(String orderNotFound) {
        super(orderNotFound);
    }
}
