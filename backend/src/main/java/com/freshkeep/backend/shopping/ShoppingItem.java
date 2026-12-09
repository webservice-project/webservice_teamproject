package com.freshkeep.backend.shopping;

import jakarta.persistence.*;

@Entity
@Table(name = "shopping_items")
public class ShoppingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;          // 장볼 품목명 (예: 서울우유, 양파)

    @Column(nullable = false)
    private int quantity;         // 구매 수량 (기본 1)

    private String reason;        // 사유 (예: "유통기한 만료", "레시피 부족 재료", "직접 추가")

    @Column(nullable = false)
    private boolean purchased;    // 구매 완료 체크 여부

    protected ShoppingItem() {
    }

    public ShoppingItem(String name, int quantity, String reason, boolean purchased) {
        this.name = name;
        this.quantity = quantity;
        this.reason = reason;
        this.purchased = purchased;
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

    public void togglePurchased() {
        this.purchased = !this.purchased;
    }

    public void update(String name, int quantity, String reason) {
        this.name = name;
        this.quantity = quantity;
        this.reason = reason;
    }
}