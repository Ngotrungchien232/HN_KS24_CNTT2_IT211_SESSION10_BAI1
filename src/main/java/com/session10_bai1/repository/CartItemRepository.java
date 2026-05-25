package com.session10_bai1.repository;




import com.session10_bai1.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository
        extends JpaRepository<CartItem, Long> {

    // Lay gio hang cua 1 user
    List<CartItem> findByUserId(String userId);

    // Kiem tra san pham da co trong gio chua
    Optional<CartItem> findByUserIdAndProductId(
            String userId, String productId);
}