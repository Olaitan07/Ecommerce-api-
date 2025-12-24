package ecommerce.services;

import ecommerce.data.models.*;
import ecommerce.data.repositories.CartItemRepository;
import ecommerce.data.repositories.OrderRepository;
import ecommerce.data.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional



    public class OrderService {

        private final UserRepository userRepository;
        private final CartItemRepository cartItemRepository;
        private final OrderRepository orderRepository;

        public Order placeOrder(String userId) {

            // 1. Find user
            User user = userRepository.findById(Long.parseLong(userId))
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));

            // 2. Get cart items
            List<CartItem> cartItems = cartItemRepository.findByUser(user);

            if (cartItems.isEmpty()) {
                throw new IllegalArgumentException("Cart is empty");
            }

            // 3. Create order
            Order order = new Order();
            order.setUser(user);
            order.setStatus(OrderStatus.PENDING);

            BigDecimal totalAmount = BigDecimal.ZERO;

            // 4. Convert CartItem -> OrderItem
            for (CartItem cartItem : cartItems) {

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setProduct(cartItem.getProduct());
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setPrice(cartItem.getPrice());

                order.getOrderItems().add(orderItem);

                totalAmount = totalAmount.add(cartItem.getPrice());
            }

            order.setTotalAmount(totalAmount);

            // 5. Save order (cascade saves order items)
            Order savedOrder = orderRepository.save(order);

            // 6. Clear cart
            cartItemRepository.deleteAll(cartItems);

            return savedOrder;
        }
    }


