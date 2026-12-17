package Domain.Cart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import Domain.Member.MemberGrade;
import Domain.Product.Price;
import Domain.Product.Product;
import Domain.Product.Quantity;
import Domain.Product.Stock;

public class Cart {
	private final List<CartItem> items = new ArrayList<>();

	public void addItem(Stock stock, Quantity quantity) {
		Objects.requireNonNull(stock);
		Objects.requireNonNull(quantity);

		stock.reduceQuantity(quantity);

		Product product = stock.getProduct();
		for (int i = 0; i < items.size(); i++) {
			CartItem item = items.get(i);
			if (item.product().getId() == product.getId()) {
				items.set(i, new CartItem(product, item.quantity().add(quantity)));
				return;
			}
		}
		items.add(new CartItem(product, quantity));
	}

	public Price calculateTotal() {
		Price total = Price.zero();
		for (CartItem item : items) {
			total = total.add(item.getSubtotal());
		}
		return total;
	}

	public Price calculateTotalWithShipping(MemberGrade grade) {
		Objects.requireNonNull(grade);
		return calculateTotal().add(grade.getShippingFee());
	}

	public void clear() {
		items.clear();
	}

	public List<CartItem> getItems() {
		return Collections.unmodifiableList(items);
	}

	public boolean isEmpty() {
		return items.isEmpty();
	}
}