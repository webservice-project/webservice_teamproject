package com.freshkeep.backend.shopping;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {
    List<ShoppingItem> findAllByOrderByPurchasedAscIdDesc();

    boolean existsByNameAndPurchasedFalse(String name);
}