package _27292.q1;

import java.util.Date;

public class Purchase extends StockItem {
    private Date purchaseDate;
    private int purchasedQuantity;
    private String supplierNamePurchase;

    public Purchase(int id, Date c, Date u,
                    String w, String loc, String phone,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int qtyAvail, int reorder,
                    Date purchaseDate, int purchasedQuantity, String suppName) {
        super(id, c, u, w, loc, phone, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                qtyAvail, reorder);

        if (purchasedQuantity <= 0)
            throw new IllegalArgumentException("Quantity must be > 0");

        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierNamePurchase = suppName;
    }
}
