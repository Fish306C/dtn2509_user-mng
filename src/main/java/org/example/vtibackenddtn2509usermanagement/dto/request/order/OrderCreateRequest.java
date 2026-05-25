package org.example.vtibackenddtn2509usermanagement.dto.request.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreateRequest
{
    @NotEmpty(message = "Order has no item.")
    @Valid
    private List<OrderItemRequest> itemList;

    @NotBlank
    private String coupon;
}
