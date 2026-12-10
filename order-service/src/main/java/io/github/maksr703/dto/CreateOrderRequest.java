package io.github.maksr703.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.util.List;

public record CreateOrderRequest(

    @NotEmpty
    List<@Valid CreateOrderItemRequest> items,

    @NotBlank
    @Pattern(regexp = "^[A-Z]{3}$")
    String currency
) {

}
