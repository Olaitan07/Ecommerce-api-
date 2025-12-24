package ecommerce.dto;

import ecommerce.data.models.OrderItem;
import ecommerce.data.models.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Data

public class OrderResponse {
    private Long orderId;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private List<OrderItemDTO> orderItems;
    private LocalDateTime createdAt;
}
