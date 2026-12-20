package com.namal.order_management.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrderRequest(

        @NotNull(message = "Customer id is required")
        Long customerId,

        @NotEmpty(message = "An order must have at least one item")
        @Valid
        List<OrderItemRequest> items
) {

}
