package com.session10_bai1.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AddToCartRequest {

    @NotBlank(message = "UserId khong duoc de trong")
    private String userId;

    @NotBlank(message = "ProductId khong duoc de trong")
    private String productId;

    @NotNull(message = "So luong khong duoc null")
    @Min(value = 1, message = "So luong phai lon hon 0")
    private Integer quantity;

    public AddToCartRequest() {}

    public String getUserId() { return userId; }
    public String getProductId() { return productId; }
    public Integer getQuantity() { return quantity; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setProductId(String productId) { this.productId = productId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
