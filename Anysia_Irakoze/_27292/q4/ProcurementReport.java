package _27292.q4;

import java.util.Date;
import java.util.Scanner;

// 2 Organization
class Organization extends Entity {
    private String orgName, address, contactEmail, orgCode, rssbNumber;
    public Organization(int id, Date c, Date u, String orgName, String address, String contactEmail, String orgCode, String rssbNumber){
        super(id,c,u);
        if(rssbNumber==null||rssbNumber.length()!=8) throw new IllegalArgumentException("rssbNumber=8 digits");
        if(contactEmail==null||!contactEmail.contains("@")) throw new IllegalArgumentException("invalid email");
        this.orgName=orgName; this.address=address; this.contactEmail=contactEmail; this.orgCode=orgCode; this.rssbNumber=rssbNumber;
    }
}

// 3 Department
class Department extends Organization {
    private String deptName, deptCode, managerName;
    public Department(int id, Date c, Date u, String orgName, String address, String contactEmail, String orgCode, String rssbNumber, String deptName, String deptCode, String managerName){
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber);
        if(deptCode==null||deptCode.length()<3) throw new IllegalArgumentException("deptCode>=3 chars");
        this.deptName=deptName; this.deptCode=deptCode; this.managerName=managerName;
    }
}

// 4 Supplier
class Supplier extends Department {
    private String supplierName, supplierTIN, contact;
    public Supplier(int id, Date c, Date u, String orgName, String address, String contactEmail, String orgCode, String rssbNumber,
                    String deptName, String deptCode, String managerName,
                    String supplierName, String supplierTIN, String contact) {
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName);
        if(supplierTIN==null||supplierTIN.length()!=9) throw new IllegalArgumentException("TIN=9 digits");
        if(contact==null||contact.length()!=10) throw new IllegalArgumentException("phone 10 digits");
        this.supplierName=supplierName; this.supplierTIN=supplierTIN; this.contact=contact;
    }
}

// 5 Product
class Product extends Supplier {
    private String productName; private double unitPrice; private int quantity;
    public Product(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                   String deptName,String deptCode,String managerName,
                   String supplierName,String supplierTIN,String contact,
                   String productName,double unitPrice,int quantity){
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact);
        if(unitPrice<=0) throw new IllegalArgumentException("unitPrice>0");
        if(quantity<0) throw new IllegalArgumentException("qty>=0");
        this.productName=productName; this.unitPrice=unitPrice; this.quantity=quantity;
    }
    public double getTotal(){ return unitPrice * quantity; }
}

// 6 PurchaseOrder
class PurchaseOrder extends Product {
    private String poNumber; private Date orderDate; private double totalAmount;
    public PurchaseOrder(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                         String deptName,String deptCode,String managerName,
                         String supplierName,String supplierTIN,String contact,
                         String productName,double unitPrice,int quantity,
                         String poNumber, Date orderDate, double totalAmount) {
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact,productName,unitPrice,quantity);
        if(totalAmount<=0) throw new IllegalArgumentException("total>0");
        this.poNumber=poNumber; this.orderDate=orderDate; this.totalAmount=totalAmount;
    }
    public double getTotalAmount(){ return totalAmount; }
}

// 7 Delivery
class Delivery extends PurchaseOrder {
    private Date deliveryDate; private String deliveredBy;
    public Delivery(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                    String deptName,String deptCode,String managerName,
                    String supplierName,String supplierTIN,String contact,
                    String productName,double unitPrice,int quantity,
                    String poNumber, Date orderDate, double totalAmount,
                    Date deliveryDate, String deliveredBy){
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact,productName,unitPrice,quantity,poNumber,orderDate,totalAmount);
        if(deliveryDate==null) throw new IllegalArgumentException("deliveryDate not null");
        this.deliveryDate=deliveryDate; this.deliveredBy=deliveredBy;
    }
}

// 8 Inspection
class Inspection extends Delivery {
    private String inspectorName; private String status; private String remarks;
    public Inspection(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                      String deptName,String deptCode,String managerName,
                      String supplierName,String supplierTIN,String contact,
                      String productName,double unitPrice,int quantity,
                      String poNumber, Date orderDate, double totalAmount,
                      Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact,productName,unitPrice,quantity,poNumber,orderDate,totalAmount,deliveryDate,deliveredBy);
        if (!"Passed".equalsIgnoreCase(status) && !"Failed".equalsIgnoreCase(status)) throw new IllegalArgumentException("status must be Passed/Failed");
        this.inspectorName=inspectorName; this.status=status; this.remarks=remarks;
    }
    public String getStatus(){ return status; }
}

// 9 Invoice
class Invoice extends Inspection {
    private String invoiceNo; private double invoiceAmount;
    public Invoice(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                   String deptName,String deptCode,String managerName,
                   String supplierName,String supplierTIN,String contact,
                   String productName,double unitPrice,int quantity,
                   String poNumber, Date orderDate, double totalAmount,
                   Date deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact,productName,unitPrice,quantity,poNumber,orderDate,totalAmount,deliveryDate,deliveredBy,inspectorName,status,remarks);
        if(invoiceAmount<=0) throw new IllegalArgumentException("amount>0");
        this.invoiceNo=invoiceNo; this.invoiceAmount=invoiceAmount;
    }
    public double getInvoiceAmount(){ return invoiceAmount; }
}

// 10 ProcurementReport (final) — calculateTotal()
public final class ProcurementReport extends Invoice {
    private Date reportDate; private String summary;
    public ProcurementReport(int id, Date c, Date u, String orgName,String address,String contactEmail,String orgCode,String rssbNumber,
                             String deptName,String deptCode,String managerName,
                             String supplierName,String supplierTIN,String contact,
                             String productName,double unitPrice,int quantity,
                             String poNumber, Date orderDate, double totalAmount,
                             Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             Date reportDate, String summary) {
        super(id,c,u,orgName,address,contactEmail,orgCode,rssbNumber,deptName,deptCode,managerName,supplierName,supplierTIN,contact,productName,unitPrice,quantity,poNumber,orderDate,totalAmount,deliveryDate,deliveredBy,inspectorName,status,remarks,invoiceNo,invoiceAmount);
        this.reportDate = reportDate; this.summary = summary;
    }

    // calculateTotal() = sum of invoice amounts; demo uses single invoice amount
    public double calculateTotal(double... invoices) {
        double sum=0;
        for(double a: invoices) if(a>0) sum+=a;
        return sum;
    }

    // demo main
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter invoice amount: ");
        double amt=sc.nextDouble();
        ProcurementReport pr = new ProcurementReport(1,new Date(),new Date(),"Org","Addr","a@b.com","OC","12345678","Dept","D01","Mgr","Supplier","123456789","0780000000","Item",100,1,"PO001",new Date(),100, new Date(),"Driver","Inspector","Passed","OK","INV001",amt,new Date(),"Summary");
        double total = pr.calculateTotal(amt);
        System.out.println("Total Purchase Amount: " + total + " 27292");
    }
}
