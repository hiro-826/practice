package Application;

import java.util.ArrayList;
import java.util.List;

import Application.Dto.CartDto;
import Application.Dto.CartItemDto;
import Application.Dto.ShipmentDto;
import Application.Dto.StockDto;
import Domain.Cart.Cart;
import Domain.Member.MemberGrade;
import Domain.Product.Quantity;
import Domain.Product.Stock;
import Domain.Shipping.Address;
import Domain.Shipping.Shipment;

public class ShoppingService {
	private final List<Stock> stocks;
	private final Cart cart;

	public ShoppingService(List<Stock> initialStocks) {
		this.stocks = new ArrayList<>(initialStocks);
		this.cart = new Cart();
	}

	public List<StockDto> getStockList() {
		return stocks.stream()
				.map(s -> new StockDto(
						s.getId(),
						s.getProduct().getId(),
						s.getProduct().getName(),
						s.getProduct().getPrice().amount(),
						s.getQuantity().value()))
				.toList();
	}

	public void addToCart(int stockId, int quantityValue) {
		Stock stock = stocks.stream()
				.filter(s -> s.getId() == stockId)
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("指定された在庫が見つかりません。ID: " + stockId));
		cart.addItem(stock, new Quantity(quantityValue));
	}

	public CartDto getCart(int memberGradeCode) {
		MemberGrade grade = MemberGrade.fromCode(memberGradeCode);
		var items = cart.getItems().stream()
				.map(i -> new CartItemDto(i.product().getName(), i.quantity().value(), i.getSubtotal().amount()))
				.toList();
		return new CartDto(
				items,
				cart.calculateTotal().amount(),
				grade.getShippingFee().amount(),
				cart.calculateTotalWithShipping(grade).amount(),
				cart.isEmpty());
	}

	public ShipmentDto confirmOrder(Address address) {
		if (cart.isEmpty()) {
			throw new IllegalStateException("カートが空のため注文を確定できません。");
		}
		Shipment shipment = new Shipment(address, cart.getItems());
		var items = shipment.items().stream()
				.map(i -> new CartItemDto(i.product().getName(), i.quantity().value(), i.getSubtotal().amount()))
				.toList();
		cart.clear();
		return new ShipmentDto(shipment.address().value(), items);
	}
}