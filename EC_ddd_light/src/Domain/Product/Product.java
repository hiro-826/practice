package Domain.Product;


import java.util.Objects;

public class Product {
	private final int id;
	private final String name;
	private final Price price;

	public Product(int id, String name, Price price) {
		if (id <= 0) {
			throw new IllegalArgumentException("商品IDは正の整数である必要があります。");
		}
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("商品名を空文字にすることはできません。");
		}
		this.id = id;
		this.name = name;
		this.price = Objects.requireNonNull(price);
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Price getPrice() {
		return price;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Product product = (Product) o;
		return id == product.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}
