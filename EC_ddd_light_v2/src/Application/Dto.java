package Application;

import java.util.List;

public class Dto {
    public record StockDto(int stockId, int productId, String productName, int price, int quantity) {}
    public record CartItemDto(String productName, int quantity, int subtotal) {}
    public record CartDto(
        List<CartItemDto> items,
        int cartTotalAmount,          // カートの合計金額
        int shippingFee,              // 送料
        int totalWithShippingAmount,  // 送料込みの合計金額
        boolean isEmpty
    ) {}
    public record ShipmentDto(String address, List<CartItemDto> items) {}
}