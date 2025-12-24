package ecommerce.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
@Data
@RequiredArgsConstructor
public class ProductRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private String stockQuantity;
    private String category;
    private String imageUrl;
    private Boolean active = true;
}
