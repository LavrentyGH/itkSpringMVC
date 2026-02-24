package org.example.itkspringmvc.exceptions;

import org.apache.logging.log4j.message.Message;

import java.util.function.Supplier;

public class UserNotFoundExceptions extends RuntimeException {
    public UserNotFoundExceptions(String message) {
        super(message);
    }
}
