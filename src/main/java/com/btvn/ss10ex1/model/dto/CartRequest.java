package com.btvn.ss10ex1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartRequest {

    @NotBlank(message = "User ID không được để trống")
    private String userId;

    @NotBlank(message = "Product ID không được để trống")
    private String productId;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng sản phẩm thêm vào giỏ phải lớn hơn hoặc bằng 1")
    private Integer quantity;
}