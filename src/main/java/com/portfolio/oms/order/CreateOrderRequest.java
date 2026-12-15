package com.portfolio.oms.order;
import jakarta.validation.constraints.*; import java.util.List;
public record CreateOrderRequest(@NotNull Long customerId,@NotEmpty List<@Valid Item> items) {
 public record Item(@NotNull Long productId,@Min(1) int quantity) {}
}