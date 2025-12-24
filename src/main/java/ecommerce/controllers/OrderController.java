package ecommerce.controllers;

import ecommerce.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
    @RestController
    @RequestMapping("/api/v1/orders")
    @RequiredArgsConstructor
    public class OrderController {

        private final OrderService orderService;

        @PostMapping("/place")
        public ResponseEntity<String> placeOrder(
                @RequestParam String userId) {

            orderService.placeOrder(userId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Order placed successfully");
        }
    }


