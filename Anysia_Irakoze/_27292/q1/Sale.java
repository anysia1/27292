package _27292.q1;

import java.util.Date;

public class Sale extends Purchase {
    private Date saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, Date c, Date u,
                String w, String loc, String phone,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int qtyAvail, int reorder,
                Date purchaseDate, int purchasedQty, String suppName,
                Date saleDate, int soldQuantity, String customerName) {
        super(id, c, u, w, loc, phone, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                qtyAvail, reorder,
                purchaseDate, purchasedQty, suppName);

        if (soldQuantity <= 0)
            throw new IllegalArgumentException("Sold qty must be > 0");

        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }
}

