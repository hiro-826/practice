package Domain.Member.MemberGrade;

public enum MemberGrade {
    REGULAR(1, "一般会員"),
    GOLD(2, "ゴールド会員");

    private final int code;
    private final String label;

    MemberGrade(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public static MemberGrade fromCode(int code) {
        for (MemberGrade grade : values()) {
            if (grade.code == code) return grade;
        }
        throw new IllegalArgumentException("不正な会員グレードです: " + code);
    }

    public boolean isGold() {
        return this == GOLD;
    }
}