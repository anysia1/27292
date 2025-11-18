package _27292.q3;

import java.util.Date;
import java.util.Scanner;

// 2. TaxAuthority
class TaxAuthority extends Entity {
    private String authorityName, region, email;
    public TaxAuthority(int id, Date c, Date u, String authorityName, String region, String email){
        super(id,c,u);
        if(email==null||!email.contains("@")) throw new IllegalArgumentException("invalid email");
        this.authorityName=authorityName; this.region=region; this.email=email;
    }
}

// 3. TaxCategory
class TaxCategory extends TaxAuthority {
    private String categoryName, code; private double rate;
    public TaxCategory(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code){
        super(id,c,u,authorityName,region,email);
        if(rate<=0) throw new IllegalArgumentException("rate>0");
        if(code==null||code.length()<3) throw new IllegalArgumentException("code>=3 chars");
        this.categoryName=categoryName; this.rate=rate; this.code=code;
    }
    public double getRate(){ return rate; }
}

// 4. Taxpayer
class Taxpayer extends TaxCategory {
    private String tin, taxpayerName, address;
    public Taxpayer(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id,c,u,authorityName,region,email,categoryName,rate,code);
        if(tin==null||tin.length()!=9) throw new IllegalArgumentException("TIN 9 digits");
        this.tin=tin; this.taxpayerName=taxpayerName; this.address=address;
    }
}

// 5. Employer
class Employer extends Taxpayer {
    private String employerName, employerTIN, contact;
    public Employer(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact){
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address);
        if(employerTIN==null||employerTIN.length()!=9) throw new IllegalArgumentException("valid TIN");
        if(contact==null||contact.length()!=10) throw new IllegalArgumentException("phone 10 digits");
        this.employerName=employerName; this.employerTIN=employerTIN; this.contact=contact;
    }
}

// 6. Employee
class Employee extends Employer {
    private String employeeName, employeeTIN; private double salary;
    public Employee(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN){
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address,employerName,employerTIN,contact);
        if(salary <= 0) throw new IllegalArgumentException("salary>0");
        this.employeeName=employeeName; this.salary=salary; this.employeeTIN=employeeTIN;
    }
    public double getSalary(){ return salary; }
}

// 7. TaxDeclaration
class TaxDeclaration extends Employee {
    private String declarationMonth; private double totalIncome;
    public TaxDeclaration(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome){
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address,employerName,employerTIN,contact,employeeName,salary,employeeTIN);
        if(totalIncome < 0) throw new IllegalArgumentException("income>=0");
        this.declarationMonth=declarationMonth; this.totalIncome=totalIncome;
    }
    public double getTotalIncome(){ return totalIncome; }
}

// 8. TaxAssessment
class TaxAssessment extends TaxDeclaration {
    private Date assessmentDate; private double assessedTax;
    public TaxAssessment(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         Date assessmentDate, double assessedTax){
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address,employerName,employerTIN,contact,employeeName,salary,employeeTIN,declarationMonth,totalIncome);
        if(assessedTax < 0) throw new IllegalArgumentException("tax>=0");
        this.assessmentDate=assessmentDate; this.assessedTax=assessedTax;
    }
    public double getAssessedTax(){ return assessedTax; }
}

// 9. Payment
class Payment extends TaxAssessment {
    private Date paymentDate; private double paymentAmount;
    public Payment(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   Date assessmentDate, double assessedTax,
                   Date paymentDate, double paymentAmount){
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address,employerName,employerTIN,contact,employeeName,salary,employeeTIN,declarationMonth,totalIncome,assessmentDate,assessedTax);
        if(paymentAmount <= 0) throw new IllegalArgumentException("payment>0");
        this.paymentDate=paymentDate; this.paymentAmount=paymentAmount;
    }
    public double getPaymentAmount(){ return paymentAmount; }
}

// 10. TaxRecord (final) — computeTax()
public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, Date c, Date u, String authorityName, String region, String email, String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     Date assessmentDate, double assessedTax,
                     Date paymentDate, double paymentAmount,
                     String receiptNo) {
        super(id,c,u,authorityName,region,email,categoryName,rate,code,tin,taxpayerName,address,employerName,employerTIN,contact,employeeName,salary,employeeTIN,declarationMonth,totalIncome,assessmentDate,assessedTax,paymentDate,paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = assessedTax;
    }

    // computeTax() = (salary × rate) – credits (simple: no credits param here)
    public double computeTax(double salary, double rate, double credits) {
        double tax = salary * rate;
        tax -= credits;
        if (tax < 0) tax = 0;
        return tax;
    }

    // Demo main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter tax rate (e.g., 0.30): ");
        double rate = sc.nextDouble();
        System.out.print("Enter credits amount: ");
        double credits = sc.nextDouble();

        TaxRecord tr = new TaxRecord(1, new Date(), new Date(), "TRA", "Kigali", "a@b.com", "SalaryTax", rate, "STX",
                "123456789", "Anysia", "addr", "Emp", "987654321", "0780000000",
                "Anysia", salary, "123456789", "2025-11", salary,
                new Date(), 0, new Date(), 0, "RCPT001");

        double payable = tr.computeTax(salary, rate, credits);
        System.out.println("Payable Tax: " + payable + " 27292");
    }
}
