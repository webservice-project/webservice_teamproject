package com.freshkeep.backend.shopping;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ShoppingItemRequest {

    @NotBlank(message = "품목명은 필수입니다.")
    private String name;

    @Min(value = 1, message = "수량은 1개 이상이어야 합니다.")
    private int quantity = 1;

    private String reason;

    public ShoppingItemRequest() {
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getReason() {
        return reason;
    }
}