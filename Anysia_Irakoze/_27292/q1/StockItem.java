package _27292.q1;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, java.util.Date c, java.util.Date u,
                     String w, String loc, String phone,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, c, u, w, loc, phone,
                categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit);

        if (quantityAvailable < 0 || reorderLevel < 0)
            throw new IllegalArgumentException("Values ≥ 0");

        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }
}

