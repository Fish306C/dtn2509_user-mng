package org.example.vtibackenddtn2509usermanagement.controller;

import jakarta.validation.Valid;
import org.example.vtibackenddtn2509usermanagement.common.BaseResponse;
import org.example.vtibackenddtn2509usermanagement.dto.request.order.OrderCreateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/orders")
public class OrderController
{
    @PostMapping
    public ResponseEntity<BaseResponse<OrderCreateRequest>> createOrder(@RequestBody @Valid OrderCreateRequest orderCreateRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(201, orderCreateRequest, "Order created successfully!"));
    }
}
