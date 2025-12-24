package ecommerce.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@NoArgsConstructor

public class CartItemResponseDTO {

    private Long productId;
    private String productName;
    private int quantity;
    private BigDecimal price;
}
