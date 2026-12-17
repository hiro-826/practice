import java.util.List;

import Application.ShoppingService;
import Domain.Product.Price;
import Domain.Product.Product;
import Domain.Product.Quantity;
import Domain.Product.Stock;
import Presentation.Program;

public class Main {
	public static void main(String[] args) {
		List<Stock> initialStocks = List.of(
			new Stock(1, new Product(1, "軽量DDDJava入門書＿v２", new Price(5800)), new Quantity(10)),
			new Stock(2, new Product(2, "ワイヤレスマウス", new Price(3900)), new Quantity(5)),
			new Stock(3, new Product(3, "USBメモリ 64GB", new Price(1500)), new Quantity(0))
		);

		ShoppingService service = new ShoppingService(initialStocks);
		Program program = new Program(service);
		program.run();
	}
}