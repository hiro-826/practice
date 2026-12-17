package Domain.Shipping.ShippingFeeCalculator;

import java.util.Objects;

import Domain.Member.MemberGrade.MemberGrade;
import Domain.Product.Price.Price;

public class ShippingFeeCalculator {
    private static final Price STANDARD_SHIPPING_FEE = new Price(500);

    public Price calculate(MemberGrade grade) {
        Objects.requireNonNull(grade, "会員グレードは必須です。");
        return grade.isGold() ? Price.zero() : STANDARD_SHIPPING_FEE;
    }
}