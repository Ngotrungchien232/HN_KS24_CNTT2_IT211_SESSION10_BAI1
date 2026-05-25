package com.session10_bai1.service;

import com.session10_bai1.entity.CartItem;
import com.session10_bai1.dto.AddToCartRequest;

import com.session10_bai1.repository.CartItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    // Them san pham vao gio hang
    public CartItem addToCart(AddToCartRequest request) {

        log.info("Bat dau xu ly them vao gio hang."
                        + " UserId: {} | ProductId: {} | So luong: {}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity());

        // Kiem tra san pham da co trong gio chua
        Optional<CartItem> existing = cartItemRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId());

        CartItem cartItem;

        if (existing.isPresent()) {
            // San pham da co -> cong don so luong
            cartItem = existing.get();
            int oldQty = cartItem.getQuantity();
            int newQty = oldQty + request.getQuantity();
            cartItem.setQuantity(newQty);

            log.info("San pham da co trong gio, cong don so luong."
                            + " ProductId: {} | Cu: {} | Them: {} | Moi: {}",
                    request.getProductId(),
                    oldQty,
                    request.getQuantity(),
                    newQty);

        } else {
            // Chua co -> tao moi
            cartItem = new CartItem(
                    request.getUserId(),
                    request.getProductId(),
                    request.getQuantity()
            );

            log.info("San pham chua co trong gio, tao moi."
                            + " UserId: {} | ProductId: {} | So luong: {}",
                    request.getUserId(),
                    request.getProductId(),
                    request.getQuantity());
        }

        CartItem saved = cartItemRepository.save(cartItem);

        log.info("Them vao gio hang thanh cong. CartItemId: {}",
                saved.getId());

        return saved;
    }

    // Lay gio hang cua user
    public List<CartItem> getCart(String userId) {
        log.info("Lay gio hang cua userId: {}", userId);

        List<CartItem> items = cartItemRepository
                .findByUserId(userId);

        log.info("Gio hang cua userId: {} co {} san pham",
                userId, items.size());

        return items;
    }

    // CRUD: Lay tat ca cart items
    public List<CartItem> getAllCartItems() {
        log.debug("Lay toan bo cart items");
        return cartItemRepository.findAll();
    }

    // CRUD: Lay cart item theo id
    public Optional<CartItem> getCartItemById(Long id) {
        log.debug("Lay cart item theo id: {}", id);
        return cartItemRepository.findById(id);
    }

    // CRUD: Cap nhat so luong
    public Optional<CartItem> updateCartItem(
            Long id, Integer newQuantity) {

        log.info("Cap nhat so luong cart item."
                + " Id: {} | So luong moi: {}", id, newQuantity);

        return cartItemRepository.findById(id).map(item -> {
            item.setQuantity(newQuantity);
            CartItem updated = cartItemRepository.save(item);
            log.info("Cap nhat thanh cong. CartItemId: {}", id);
            return updated;
        });
    }

    // CRUD: Xoa cart item
    public boolean deleteCartItem(Long id) {
        log.info("Xoa cart item. Id: {}", id);

        if (cartItemRepository.existsById(id)) {
            cartItemRepository.deleteById(id);
            log.info("Xoa cart item thanh cong. Id: {}", id);
            return true;
        }

        log.warn("Khong tim thay cart item de xoa. Id: {}", id);
        return false;
    }
}
