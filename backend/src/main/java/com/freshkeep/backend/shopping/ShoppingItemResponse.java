package com.freshkeep.backend.shopping;

public class ShoppingItemResponse {

    private Long id;
    private String name;
    private int quantity;
    private String reason;
    private boolean purchased;

    public ShoppingItemResponse(Long id, String name, int quantity, String reason, boolean purchased) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.reason = reason;
        this.purchased = purchased;
    }

    public static ShoppingItemResponse from(ShoppingItem item) {
        return new ShoppingItemResponse(
                item.getId(),
                item.getName(),
                item.getQuantity(),
                item.getReason(),
                item.isPurchased()
        );
    }

    public Long getId() {
        return id;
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

    public boolean isPurchased() {
        return purchased;
    }
}