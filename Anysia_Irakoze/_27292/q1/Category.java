package _27292.q1;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, java.util.Date c, java.util.Date u,
                    String w, String loc, String phone,
                    String categoryName, String categoryCode) {
        super(id, c, u, w, loc, phone);

        if (categoryCode.length() < 3)
            throw new IllegalArgumentException("Code must be >= 3 chars");

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }
}
