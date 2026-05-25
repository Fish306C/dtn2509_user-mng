package org.example.vtibackenddtn2509usermanagement.dto.request.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderItemRequest
{
    @NotBlank
    @Valid
    private String itemName;

    @NotNull
    @Positive
    private Integer quantity;
}
