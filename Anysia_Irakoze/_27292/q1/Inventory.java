package _27292.q1;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, java.util.Date c, java.util.Date u,
                     String w, String loc, String phone,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int qtyAvail, int reorder,
                     java.util.Date purchaseDate, int purchasedQty, String suppName,
                     java.util.Date saleDate, int soldQty, String customerName,
                     int totalItems, double stockValue) {
        super(id, c, u, w, loc, phone, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                qtyAvail, reorder,
                purchaseDate, purchasedQty, suppName,
                saleDate, soldQty, customerName);

        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }
}

