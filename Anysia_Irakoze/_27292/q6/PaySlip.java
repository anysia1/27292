import java.util.Date;
import java.util.Scanner;

// 2 Organization
class Organization extends Entity { private final String orgName, orgCode, rssbNumber, contactEmail; public Organization(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail){ super(id,c,u); if(rssbNumber==null||rssbNumber.length()!=8) throw new IllegalArgumentException("rssbNumber=8 digits"); if(contactEmail==null||!contactEmail.contains("@")) throw new IllegalArgumentException("invalid email"); this.orgName=orgName; this.orgCode=orgCode; this.rssbNumber=rssbNumber; this.contactEmail=contactEmail; } public String getOrgName(){ return orgName; } public String getOrgCode(){ return orgCode; } public String getRssbNumber(){ return rssbNumber; } public String getContactEmail(){ return contactEmail; } }

// 3 Department
class Department extends Organization { private final String deptName, deptCode, managerName; public Department(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail); if(deptCode==null||deptCode.length()<3) throw new IllegalArgumentException("deptCode>=3"); this.deptName=deptName; this.deptCode=deptCode; this.managerName=managerName; } public String getDeptName(){ return deptName; } public String getDeptCode(){ return deptCode; } public String getManagerName(){ return managerName; } }

// 4 Employee
class Employee extends Department { private final int employeeID; private final String fullName, position; private final double baseSalary; private final boolean rssbRegistered; public Employee(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName); if(employeeID < 1000) throw new IllegalArgumentException("employeeID>=1000"); if(baseSalary <= 0) throw new IllegalArgumentException("baseSalary>0"); this.employeeID=employeeID; this.fullName=fullName; this.position=position; this.baseSalary=baseSalary; this.rssbRegistered=rssbRegistered; } public double getBaseSalary(){ return baseSalary; } public boolean isRssbRegistered(){ return rssbRegistered; } public int getEmployeeID(){ return employeeID; } public String getFullName(){ return fullName; } public String getPosition(){ return position; } }

// 5 PayrollPeriod
class PayrollPeriod extends Employee { private final int month, year; private final Date startDate, endDate; public PayrollPeriod(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName,employeeID,fullName,position,baseSalary,rssbRegistered); if(month<1||month>12) throw new IllegalArgumentException("invalid month"); if(year<2000) throw new IllegalArgumentException("year>=2000"); this.month=month; this.year=year; this.startDate=startDate; this.endDate=endDate; } public int getMonth(){ return month; } public int getYear(){ return year; } public Date getStartDate(){ return startDate; } public Date getEndDate(){ return endDate; } }

// 6 SalaryStructure
class SalaryStructure extends PayrollPeriod { private final double basicPay, transportAllowance, housingAllowance; public SalaryStructure(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay,double transportAllowance,double housingAllowance){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName,employeeID,fullName,position,baseSalary,rssbRegistered,month,year,startDate,endDate); if(basicPay<0||transportAllowance<0||housingAllowance<0) throw new IllegalArgumentException("allowances>=0"); this.basicPay=basicPay; this.transportAllowance=transportAllowance; this.housingAllowance=housingAllowance; } public final double getGross(){ return basicPay + transportAllowance + housingAllowance; } public final double getBasicPay(){ return basicPay; } public double getTransportAllowance(){ return transportAllowance; } public double getHousingAllowance(){ return housingAllowance; } }

// 7 Deduction
class Deduction extends SalaryStructure { private final double rssbContribution;
    private double payeTax;
    private double loanDeduction;
    public Deduction(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance, double payeTax, double loanDeduction){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName,employeeID,fullName,position,baseSalary,rssbRegistered,month,year,startDate,endDate,basicPay,transportAllowance,housingAllowance); this.rssbContribution = getBasicPay() * 0.05; if(payeTax<0||loanDeduction<0) throw new IllegalArgumentException(">=0"); this.payeTax=payeTax; this.loanDeduction=loanDeduction; } public final double getTotalDeductions(){ return rssbContribution + payeTax + loanDeduction; } public double getRssbContribution(){ return rssbContribution; } public double getPayeTax(){ return payeTax; } public double getLoanDeduction(){ return loanDeduction; } }

// 8 Allowance
class Allowance extends Deduction { private final double overtimeHours, overtimeRate, bonus; public Allowance(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay,double transportAllowance,double housingAllowance, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName,employeeID,fullName,position,baseSalary,rssbRegistered,month,year,startDate,endDate,basicPay,transportAllowance,housingAllowance,payeTax,loanDeduction); if(overtimeHours<0||overtimeRate<0||bonus<0) throw new IllegalArgumentException(">=0"); this.overtimeHours=overtimeHours; this.overtimeRate=overtimeRate; this.bonus=bonus; } public final double getAllowances(){ return (overtimeHours * overtimeRate) + bonus; } public double getOvertimeHours(){ return overtimeHours; } public double getOvertimeRate(){ return overtimeRate; } public double getBonus(){ return bonus; } }

// 9 Payroll
class Payroll extends Allowance { private final double grossSalary, totalDeductions, netSalary; public Payroll(int id, Date c, Date u, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay,double transportAllowance,double housingAllowance, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus){ super(id,c,u,orgName,orgCode,rssbNumber,contactEmail,deptName,deptCode,managerName,employeeID,fullName,position,baseSalary,rssbRegistered,month,year,startDate,endDate,basicPay,transportAllowance,housingAllowance,payeTax,loanDeduction,overtimeHours,overtimeRate,bonus); this.grossSalary = getGross() + getAllowances(); this.totalDeductions = getTotalDeductions(); this.netSalary = grossSalary - totalDeductions; } public final double getNetSalary(){ return netSalary; } public final double getGrossSalary(){ return grossSalary; } }


// demo main moved into public PaySlip class
public class PaySlip {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter basic pay: "); double basic=sc.nextDouble();
            System.out.print("Enter transport allowance: "); double trans=sc.nextDouble();
            System.out.print("Enter housing allowance: "); double house=sc.nextDouble();
            System.out.print("Enter PAYE amount: "); double paye=sc.nextDouble();
            System.out.print("Enter loan deduction: "); double loan=sc.nextDouble();

            Date now = new Date();
            // instantiate Payroll so the class is used and calculations reuse its logic
            Payroll p = new Payroll(
                1, now, now,
                "Org", "OC", "12345678", "org@example.com",
                "Dept", "D01", "Manager",
                1000, "Employee Name", "Position",
                basic, false,
                1, 2025, now, now,
                basic, trans, house,
                paye, loan,
                0.0, 0.0, 0.0
            );

            double gross = p.getGrossSalary();
            double totalDeductions = p.getTotalDeductions();
            double net = p.getNetSalary();

            System.out.println("Gross Salary: " + gross);
            System.out.println("Total Deductions: " + totalDeductions);
            System.out.println("Net Salary: " + net);
        }
    }
}
