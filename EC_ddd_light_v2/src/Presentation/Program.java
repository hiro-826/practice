package Presentation;

import java.util.List;
import java.util.Scanner;

import Application.Dto.CartDto;
import Application.Dto.ShipmentDto;
import Application.Dto.StockDto;
import Application.ShoppingService;
import Domain.Shipping.Address;

public class Program {
	private final ShoppingService service;

	public Program(ShoppingService service) {
		this.service = service;
	}

	public void run() {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("==========================================");
			System.out.println("            ECサイトへようこそ            ");
			System.out.println("==========================================");

			Address shippingAddress = promptForAddress(scanner);
			int memberGradeCode = promptForMemberGrade(scanner);

			boolean isLoop = true;
			while (isLoop) {
				List<StockDto> stocks = service.getStockList();
				showMenu(stocks);
				System.out.print("番号を選択してください > ");

				try {
					int input = Integer.parseInt(scanner.nextLine());
					if (input >= 1 && input <= stocks.size()) {
						selectProduct(scanner, stocks.get(input - 1));
					} else if (input == 4) {
						checkout(scanner, shippingAddress, memberGradeCode);
					} else if (input == 0) {
						System.out.println("利用を終了します");
						isLoop = false;
					} else {
						System.out.println("無効な入力です");
					}
				} catch (NumberFormatException e) {
					System.out.println("【エラー】数字を入力してください。");
				}
			}
		}
	}

	private Address promptForAddress(Scanner scanner) {

		while (true) {
			try {
				System.out.print("住所を入力してください (例：大阪府吹田市1-1) > ");
				return new Address(scanner.nextLine());
			} catch (IllegalArgumentException | NullPointerException e) {
				System.out.println("入力された住所が無効です。再度入力してください。");
			}
		}
	}

	private void showMenu(List<StockDto> stocks) {
		System.out.println("\n-----商品一覧----");
		for (int i = 0; i < stocks.size(); i++) {
			StockDto stock = stocks.get(i);
			System.out.println((i + 1) + ": [" + stock.productId() + "] " + stock.productName() + " (" + stock.price()
					+ "円) - 在庫: " + stock.quantity() + "個");
		}
		System.out.println("-----------------");
		System.out.println("4: カートの確認と購入手続き");
		System.out.println("0: 終了");
	}

	private void selectProduct(Scanner scanner, StockDto stock) {
		if (stock.quantity() <= 0) {
			System.out.println("【エラー】「" + stock.productName() + "」は在庫切れ（0個）のため購入できません。");
			return;
		}
		System.out.print("「" + stock.productName() + "」を何個購入しますか？ > ");
		try {
			int count = Integer.parseInt(scanner.nextLine());
			service.addToCart(stock.stockId(), count);
			System.out.println("カートに「" + stock.productName() + "」を " + count + " 個追加しました。");
		} catch (Exception e) {
			System.out.println("【エラー】" + e.getMessage());
		}
	}

	private void checkout(Scanner scanner, Address shippingAddress, int memberGradeCode) {
		CartDto cart = service.getCart(memberGradeCode);
		if (cart.isEmpty()) {
			System.out.println("\nカートは空です。");
			return;
		}
		System.out.println("\n----- カートの内容 -----");
		cart.items().forEach(item -> System.out
				.println("・" + item.productName() + " x " + item.quantity() + "個 = 小計" + item.subtotal() + "円"));
		System.out.println("------------------------");
		System.out.println("カートの合計金額: " + cart.cartTotalAmount() + " 円");
		System.out.println("送料: " + cart.shippingFee() + " 円");
		System.out.println("送料込みの合計金額: " + cart.totalWithShippingAmount() + " 円");
		System.out.println("配送先: " + shippingAddress.value());

		System.out.print("\n購入を確定しますか？ (1: はい / 0: いいえ) > ");
		try {
			int choice = Integer.parseInt(scanner.nextLine());
			if (choice == 1) {
				ShipmentDto shipment = service.confirmOrder(shippingAddress);
				printShippingSlip(shipment);
				System.out.println("購入処理が完了しました。");
			} else {
				System.out.println("購入手続きをキャンセルしました。");
			}
		} catch (Exception e) {
			System.out.println("【エラー】数字で選択してください。");
		}
	}

	private int promptForMemberGrade(Scanner scanner) {
		while (true) {
			try {
				System.out.print("会員グレードを選択してください (1: 一般会員[送料500円] / 2: ゴールド会員[送料無料]) > ");
				int code = Integer.parseInt(scanner.nextLine());
				if (code == 1 || code == 2)
					return code;
				System.out.println("1 または 2 を入力してください。");
			} catch (NumberFormatException e) {
				System.out.println("【エラー】数字を入力してください。");
			}
		}
	}

	private void printShippingSlip(ShipmentDto shipment) {
		System.out.println("========================================");
		System.out.println(" 発送伝票");
		System.out.println(" お届け先: " + shipment.address());
		System.out.println("----------------------------------------");
		System.out.println(" 品目一覧:");
		shipment.items().forEach(item -> System.out.printf("  - %s x %d個 (小計: %d円)%n", item.productName(),
				item.quantity(), item.subtotal()));
		System.out.println("========================================");

	}
}