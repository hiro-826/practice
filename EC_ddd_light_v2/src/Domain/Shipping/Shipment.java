package Domain.Shipping;



import java.util.List;
import java.util.Objects;

import Domain.Cart.CartItem;

public record Shipment(Address address, List<CartItem> items) {
	public Shipment {
		Objects.requireNonNull(address);
		items = List.copyOf(items);
	}
}