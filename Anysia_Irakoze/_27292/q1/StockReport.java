package _27292.q1;

import java.util.Date;

public final class StockReport extends Inventory {
    private Date reportDate;
    private String remarks;

    public StockReport(int id, Date c, Date u,
                       String w, String loc, String phone,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int qtyAvail, int reorder,
                       Date purchaseDate, int purchasedQty, String suppName,
                       Date saleDate, int soldQty, String customerName,
                       int totalItems, double stockValue,
                       Date reportDate, String remarks) {
        super(id, c, u, w, loc, phone, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                qtyAvail, reorder,
                purchaseDate, purchasedQty, suppName,
                saleDate, soldQty, customerName,
                totalItems, stockValue);

        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public void generateReport() {
        System.out.println("===== STOCK REPORT =====");
//        System.out.println("Total Items: " + totalItems);
//        System.out.println("Stock Value: " + stockValue);
        System.out.println("Remarks: " + remarks);
        System.out.println("Student ID: 27292");
    }
}
