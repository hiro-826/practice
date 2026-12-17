package Domain.Member;

import Domain.Product.Price;

public enum MemberGrade {
	REGULAR(1, "一般会員", new Price(500)), GOLD(2, "ゴールド会員", Price.zero());

	private final int code;
	private final String label;
	private final Price shippingFee;

	MemberGrade(int code, String label, Price shippingFee) {
		this.code = code;
		this.label = label;
		this.shippingFee = shippingFee;
	}

	public static MemberGrade fromCode(int code) {
		for (MemberGrade grade : values()) {
			if (grade.code == code) {
				return grade;
			}
		}
		throw new IllegalArgumentException("会員グレードは 1(一般) または 2(ゴールド) を選択してください。");
	}

	public String getLabel() {
		return label;
	}

	public Price getShippingFee() {
		return shippingFee;
	}
}