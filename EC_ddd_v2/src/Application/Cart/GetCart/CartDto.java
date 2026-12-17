package Application.Cart.GetCart;

import java.util.List;

public record CartDto(
    List<CartItemDto> items,
    int cartTotalAmount,
    int shippingFee,
    int totalWithShippingAmount,
    boolean isEmpty
) {}