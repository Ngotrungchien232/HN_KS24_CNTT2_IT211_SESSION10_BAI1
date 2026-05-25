package com.session10_bai1.controller;


import com.session10_bai1.dto.AddToCartRequest;
import com.session10_bai1.entity.CartItem;
import com.session10_bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Them san pham vao gio hang
    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            @Valid @RequestBody AddToCartRequest request) {

        log.info("Nhan request them vao gio hang."
                        + " UserId: {} | ProductId: {} | So luong: {}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity());

        CartItem result = cartService.addToCart(request);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    // Lay gio hang cua user
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId) {

        log.info("Nhan request lay gio hang. UserId: {}", userId);

        List<CartItem> items = cartService.getCart(userId);
        return ResponseEntity.ok(items);
    }

    // CRUD: Lay tat ca
    @GetMapping
    public ResponseEntity<List<CartItem>> getAllCartItems() {
        log.debug("Nhan request lay tat ca cart items");
        return ResponseEntity.ok(cartService.getAllCartItems());
    }

    // CRUD: Cap nhat so luong
    @PutMapping("/{id}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        log.info("Nhan request cap nhat cart item."
                + " Id: {} | So luong moi: {}", id, quantity);

        if (quantity <= 0) {
            log.warn("Hanh vi bat thuong: So luong cap nhat <= 0."
                    + " Id: {} | So luong: {}", id, quantity);
            return ResponseEntity.badRequest().build();
        }

        return cartService.updateCartItem(id, quantity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CRUD: Xoa cart item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCartItem(@PathVariable Long id) {
        log.info("Nhan request xoa cart item. Id: {}", id);

        if (cartService.deleteCartItem(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}