package com.freshkeep.backend.shopping;

import com.freshkeep.backend.food.Food;
import com.freshkeep.backend.food.FoodRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ShoppingItemService {

    private final ShoppingItemRepository shoppingItemRepository;
    private final FoodRepository foodRepository;

    public ShoppingItemService(ShoppingItemRepository shoppingItemRepository, FoodRepository foodRepository) {
        this.shoppingItemRepository = shoppingItemRepository;
        this.foodRepository = foodRepository;
    }

    public List<ShoppingItemResponse> getAllItems() {
        return shoppingItemRepository.findAllByOrderByPurchasedAscIdDesc()
                .stream()
                .map(ShoppingItemResponse::from)
                .toList();
    }

    @Transactional
    public ShoppingItemResponse createItem(ShoppingItemRequest request) {
        String reason = (request.getReason() == null || request.getReason().isBlank())
                ? "직접 추가"
                : request.getReason();
        int quantity = request.getQuantity() > 0 ? request.getQuantity() : 1;

        ShoppingItem item = new ShoppingItem(request.getName(), quantity, reason, false);
        return ShoppingItemResponse.from(shoppingItemRepository.save(item));
    }

    @Transactional
    public List<ShoppingItemResponse> addFromExpiringAndExpiredFoods() {
        LocalDate today = LocalDate.now();
        LocalDate threeDaysLater = today.plusDays(3);

        List<Food> expiredFoods = foodRepository.findByExpirationDateBefore(today);
        List<Food> expiringFoods = foodRepository.findByExpirationDateBetween(today, threeDaysLater);

        List<ShoppingItemResponse> addedItems = new ArrayList<>();

        for (Food food : expiredFoods) {
            if (!shoppingItemRepository.existsByNameAndPurchasedFalse(food.getName())) {
                ShoppingItem saved = shoppingItemRepository.save(
                        new ShoppingItem(food.getName(), 1, "유통기한 만료", false)
                );
                addedItems.add(ShoppingItemResponse.from(saved));
            }
        }

        for (Food food : expiringFoods) {
            if (!shoppingItemRepository.existsByNameAndPurchasedFalse(food.getName())) {
                ShoppingItem saved = shoppingItemRepository.save(
                        new ShoppingItem(food.getName(), 1, "유통기한 임박 (D-3 이내)", false)
                );
                addedItems.add(ShoppingItemResponse.from(saved));
            }
        }

        return addedItems;
    }

    @Transactional
    public ShoppingItemResponse togglePurchased(Long id) {
        ShoppingItem item = shoppingItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 장보기 항목을 찾을 수 없습니다. id=" + id));
        item.togglePurchased();
        return ShoppingItemResponse.from(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        if (!shoppingItemRepository.existsById(id)) {
            throw new IllegalArgumentException("해당 장보기 항목을 찾을 수 없습니다. id=" + id);
        }
        shoppingItemRepository.deleteById(id);
    }
}