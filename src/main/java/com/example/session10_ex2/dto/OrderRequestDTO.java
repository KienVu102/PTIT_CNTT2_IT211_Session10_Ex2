package com.example.session10_ex2.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {

    @NotNull(message = "User ID không được để trống")
    private Long userId;

    @NotNull(message = "Tổng số tiền không được để trống")
    @DecimalMin(value = "0.01", message = "Tổng tiền đơn hàng phải lớn hơn 0")
    private Double totalAmount;
}
