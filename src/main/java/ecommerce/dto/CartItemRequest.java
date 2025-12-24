package ecommerce.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CartItemRequest {
    private Long productId;
    private int stockQuantity;
}
