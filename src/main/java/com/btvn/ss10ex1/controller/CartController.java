package com.btvn.ss10ex1.controller;

import com.btvn.ss10ex1.model.CartItem;
import com.btvn.ss10ex1.model.dto.CartRequest;
import com.btvn.ss10ex1.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartRequest request) {
        log.info("Nhận request POST /api/cart/add từ UserId={}", request.getUserId());
        CartItem result = cartService.addToCart(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("Nhận request GET /api/cart/{}", userId);
        List<CartItem> items = cartService.getCartByUserId(userId);

        if (items.isEmpty()) {
            log.warn("Không tìm thấy giỏ hàng hoặc người dùng với UserId={}", userId);
            throw new RuntimeException("Không tìm thấy giỏ hàng hoặc người dùng với UserId=" + userId);
        }

        return ResponseEntity.ok(items);
    }
}