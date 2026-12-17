package Domain.Cart;


import java.util.Objects;

import Domain.Product.Price;
import Domain.Product.Product;
import Domain.Product.Quantity;

public record CartItem(Product product, Quantity quantity) {
	public CartItem {
		Objects.requireNonNull(product);
		Objects.requireNonNull(quantity);
		if (quantity.value() <= 0) {
			throw new IllegalArgumentException("カートに追加する数量は1以上である必要があります。");
		}
	}

	public Price getSubtotal() {
		return product.getPrice().multiply(quantity);
	}
}