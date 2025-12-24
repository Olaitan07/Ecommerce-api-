package ecommerce.controllers;


import ecommerce.dto.CartItemRequest;
import ecommerce.dto.CartItemResponseDTO;
import ecommerce.services.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartItemService cartItemService;

    @PostMapping("/{userId}")
    public ResponseEntity<String> addToCart(
            @PathVariable String userId,
            @RequestBody CartItemRequest request) {

        cartItemService.addToCart(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Item added to cart");
    }


    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFromCart(
            @RequestParam String userId,
            @RequestParam Long productId) {

        cartItemService.removeFromCart(userId, productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("Item items successfully");

    }

    @GetMapping
    public ResponseEntity<List<CartItemResponseDTO>> getCart(
            @RequestParam String userId) {

        List<CartItemResponseDTO> cartItems = cartItemService.getCart(userId);

        return ResponseEntity.status(HttpStatus.OK)
                .body(cartItems);
    }
}

