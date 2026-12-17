package Domain.Product;


import java.util.Objects;

public class Stock {
	private final int id;
	private final Product product;
	private Quantity quantity;

	public Stock(int id, Product product, Quantity initialQuantity) {
		if (id <= 0) {
			throw new IllegalArgumentException("在庫IDは正の整数である必要があります。");
		}
		this.id = id;
		this.product = Objects.requireNonNull(product);
		this.quantity = Objects.requireNonNull(initialQuantity);
	}

	public void reduceQuantity(Quantity amount) {
		this.quantity = this.quantity.subtract(amount);
	}

	public int getId() {
		return id;
	}

	public Product getProduct() {
		return product;
	}

	public Quantity getQuantity() {
		return quantity;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Stock stock = (Stock) o;
		return id == stock.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}