package Application.Cart.GetCart;

import Domain.Cart.Cart;
import Domain.Cart.ICartRepository;
import Domain.Cart.CartId.CartId;
import Domain.Member.MemberGrade.MemberGrade;
import Domain.Product.Price.Price;
import Domain.Shipping.ShippingFeeCalculator.ShippingFeeCalculator;

public class GetCartApplicationService {
    private final ICartRepository cartRepository;
    private final ShippingFeeCalculator shippingFeeCalculator = new ShippingFeeCalculator();

    public GetCartApplicationService(ICartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public CartDto execute(CartId cartId, MemberGrade grade) {
        Cart cart = cartRepository.findById(cartId).orElseGet(() -> new Cart(cartId));
        var itemDtos = cart.getItems().stream()
            .map(item -> new CartItemDto(
                item.product().getName().value(),
                item.quantity().value(),
                item.getSubtotal().amount()
            ))
            .toList();

        Price cartTotal = cart.calculateTotal();
        Price shippingFee = shippingFeeCalculator.calculate(grade);
        Price totalWithShipping = cartTotal.add(shippingFee);

        return new CartDto(
            itemDtos,
            cartTotal.amount(),
            shippingFee.amount(),
            totalWithShipping.amount(),
            cart.isEmpty()
        );
    }
}