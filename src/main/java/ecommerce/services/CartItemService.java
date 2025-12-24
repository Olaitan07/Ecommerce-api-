package ecommerce.services;

import ecommerce.data.models.CartItem;
import ecommerce.data.models.Product;
import ecommerce.data.models.User;
import ecommerce.data.repositories.CartItemRepository;
import ecommerce.data.repositories.ProductRepository;
import ecommerce.data.repositories.UserRepository;
import ecommerce.dto.CartItemRequest;
import ecommerce.dto.CartItemResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CartItemService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;

    @Transactional
    public void addToCart(String userId, CartItemRequest request) {

        // 1. Find product
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        // 2. Check stock
        if (product.getStockQuantity() < request.getStockQuantity()) {
            throw new IllegalArgumentException("Product is out of stock");
        }

        // 3. Find user
        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // 4. Check if item already exists in cart
        CartItem existingCartItem =
                cartItemRepository.findByUserAndProduct(user, product);

        if (existingCartItem != null) {
            int newQuantity =
                    existingCartItem.getStockQuantity() + request.getStockQuantity();

          //  existingCartItem.getStockQuantity();

            BigDecimal totalPrice =
                    product.getPrice().multiply(BigDecimal.valueOf(newQuantity));

            existingCartItem.setPrice(totalPrice);

            cartItemRepository.save(existingCartItem);

        } else {
            // 5. Create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setCreatedAt(cartItem.getCreatedAt());
            cartItem.setUpdatedAt(cartItem.getUpdatedAt());
            cartItem.setStockQuantity(request.getStockQuantity());

            BigDecimal totalPrice =
                    product.getPrice()
                            .multiply(BigDecimal.valueOf(request.getStockQuantity()));

            cartItem.setPrice(totalPrice);

            cartItemRepository.save(cartItem);
        }
    }

    public void removeFromCart(String userId, Long productId) {

        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        CartItem cartItem =
                cartItemRepository.findByUserAndProduct(user, product);

        if (cartItem == null) {
            throw new IllegalArgumentException("Item not found in cart");
        }

        if (cartItem.getStockQuantity() > 1) {
            int newQuantity = cartItem.getStockQuantity() - 1;
            cartItem.getStockQuantity();

            BigDecimal newPrice =
                    product.getPrice().multiply(BigDecimal.valueOf(newQuantity));

            cartItem.setPrice(newPrice);

            cartItemRepository.save(cartItem);
        } else {
            // quantity == 1 → remove item
            cartItemRepository.delete(cartItem);
        }
    }

    public List<CartItemResponseDTO> getCart(String userId) {

        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        List<CartItem> cartItems = cartItemRepository.findByUser(user);

        List<CartItemResponseDTO> response = new ArrayList<>();

        for (CartItem item : cartItems) {

            CartItemResponseDTO dto = new CartItemResponseDTO();
            dto.setProductId(item.getProduct().getId());
            dto.setProductName(item.getProduct().getName());
            dto.setQuantity(item.getStockQuantity());
            dto.setPrice(item.getPrice());

            response.add(dto);
        }

        return response;
    }

}
