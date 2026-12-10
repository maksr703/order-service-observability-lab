package io.github.maksr703.exception;

import java.util.UUID;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(UUID id) {
        super(String.format("Order id{%s} not found.", id));
    }
}
