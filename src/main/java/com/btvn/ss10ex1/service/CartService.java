package com.btvn.ss10ex1.service;

import com.btvn.ss10ex1.model.CartItem;
import com.btvn.ss10ex1.model.dto.CartRequest;
import com.btvn.ss10ex1.repository.CartRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public CartItem addToCart(CartRequest request) {
        log.info("Bắt đầu xử lý thêm sản phẩm vào giỏ: UserId={}, ProductId={}, Quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        // Tìm xem sản phẩm của user này đã tồn tại trong giỏ hàng chưa
        Optional<CartItem> existingItem = cartRepository.findByUserIdAndProductId(
                request.getUserId(), request.getProductId());

        CartItem cartItem;
        if (existingItem.isPresent()) {
            cartItem = existingItem.get();
            int oldQuantity = cartItem.getQuantity();
            cartItem.setQuantity(oldQuantity + request.getQuantity());
            log.info("Sản phẩm đã tồn tại trong giỏ. Tiến hành cộng dồn: {} + {} = {}",
                    oldQuantity, request.getQuantity(), cartItem.getQuantity());
        } else {
            cartItem = new CartItem();
            cartItem.setUserId(request.getUserId());
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            log.info("Sản phẩm chưa có trong giỏ. Tiến hành tạo mới bản ghi.");
        }

        CartItem savedItem = cartRepository.save(cartItem);
        log.info("Thêm sản phẩm vào giỏ hàng THÀNH CÔNG. CartItemId={}", savedItem.getId());
        return savedItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Truy xuất danh sách giỏ hàng cho UserId={}", userId);
        return cartRepository.findByUserId(userId);
    }

    // --- Triển khai mở rộng các hàm CRUD cơ bản ---

    public List<CartItem> getAllCartItems() {
        return cartRepository.findAll();
    }

    public void deleteCartItem(Long id) {
        log.info("Xóa CartItem có ID={}", id);
        cartRepository.deleteById(id);
    }
}