package Application;



import java.util.List;

public class Dto {
	public record StockDto(int stockId, int productId, String productName, int price, int quantity) {}
	public record CartItemDto(String productName, int quantity, int subtotal) {}
	public record CartDto(List<CartItemDto> items, int totalAmount, boolean isEmpty) {}
	public record ShipmentDto(String address, List<CartItemDto> items) {}
}