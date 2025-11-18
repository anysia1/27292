package _27292.q5;

import java.util.Date;
import java.util.Scanner;

// 2 Institution
class Institution extends Entity { private String institutionName, code, address; public Institution(int id, Date c, Date u, String institutionName, String code, String address){ super(id,c,u); if(code==null||code.length()<3) throw new IllegalArgumentException("code>=3"); this.institutionName=institutionName; this.code=code; this.address=address; } }

// 3 Department
class Department extends Institution { private String departmentName, departmentHead; public Department(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead){ super(id,c,u,institutionName,code,address); if(departmentHead==null||departmentHead.isEmpty()) throw new IllegalArgumentException("head not empty"); this.departmentName=departmentName; this.departmentHead=departmentHead; } }

// 4 Course
class Course extends Department { private String courseName, courseCode; private int credits; public Course(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits){ super(id,c,u,institutionName,code,address,departmentName,departmentHead); if(credits<=0) throw new IllegalArgumentException("credits>0"); this.courseName=courseName; this.courseCode=courseCode; this.credits=credits; } }

// 5 Instructor
class Instructor extends Course { private String instructorName, email, phone; public Instructor(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone){ super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits); if(email==null||!email.contains("@")) throw new IllegalArgumentException("invalid email"); if(phone==null||phone.length()!=10) throw new IllegalArgumentException("phone 10 digits"); this.instructorName=instructorName; this.email=email; this.phone=phone; } }

// 6 Student
class Student extends Instructor { private String studentName; private String studentID; private int age; public Student(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age){ super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits,instructorName,email,phone); if(age<=0) throw new IllegalArgumentException("age>0"); this.studentName=studentName; this.studentID=studentID; this.age=age; } public String getStudentID(){ return studentID; } }

// 7 ClassSession
class ClassSession extends Student { private Date sessionDate; private String topic; public ClassSession(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic){ super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age); if(sessionDate==null||topic==null) throw new IllegalArgumentException("session not null"); this.sessionDate=sessionDate; this.topic=topic; } }

// 8 AttendanceRecord
class AttendanceRecord extends ClassSession { private String studentIDRecord; private String sessionID; private String status; public AttendanceRecord(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String studentIDRecord, String sessionID, String status){ super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic); if(!"Present".equalsIgnoreCase(status) && !"Absent".equalsIgnoreCase(status)) throw new IllegalArgumentException("status Present/Absent"); this.studentIDRecord=studentIDRecord; this.sessionID=sessionID; this.status=status; } public String getStatus(){ return status; } }

// 9 LeaveRequest
class LeaveRequest extends AttendanceRecord { private Date requestDate; private String reason; private boolean approved; public LeaveRequest(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String studentIDRecord, String sessionID, String status, Date requestDate, String reason, boolean approved){ super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic,studentIDRecord,sessionID,status); if(reason==null||reason.isEmpty()) throw new IllegalArgumentException("reason not empty"); this.requestDate=requestDate; this.reason=reason; this.approved=approved; } public boolean isApproved(){ return approved; } }

// 10 AttendanceSummary (final) — generateSummary()
public final class AttendanceSummary extends LeaveRequest {
    private Date reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, Date c, Date u, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String studentIDRecord, String sessionID, String status, Date requestDate, String reason, boolean approved, Date reportDate, int totalPresent, int totalAbsent) {
        super(id,c,u,institutionName,code,address,departmentName,departmentHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic,studentIDRecord,sessionID,status,requestDate,reason,approved);
        this.reportDate = reportDate; this.totalPresent = totalPresent; this.totalAbsent = totalAbsent;
    }

    // generateSummary() = totalPresent / totalSessions × 100
    public double generateSummary(int totalSessions) {
        if (totalSessions <= 0) return 0;
        return ( (double) totalPresent / totalSessions ) * 100.0;
    }

    // main demo
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter total present: ");
        int p=sc.nextInt();
        System.out.print("Enter total sessions: ");
        int s=sc.nextInt();
        AttendanceSummary as = new AttendanceSummary(1,new Date(),new Date(),"Inst","COD","Addr","Dept","Head","Course","C001",3,"Inst","a@b.com","0780000000","Student","S001",20,new Date(),"Topic","S001","Sess1","Present",new Date(),"Reason",false,new Date(),p,s-p);
        double percent = as.generateSummary(s);
        System.out.println("Attendance %: " + percent + " 27292");
    }
}
