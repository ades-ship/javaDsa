package dsa;

public class StudentDetail {
    String name;
    String phoneNo;
    String emailId;
    String studId;
    public StudentDetail(String name, String phoneNo, String emailId, String studId) {
        this.name = name;
        this.phoneNo = phoneNo;
        this.emailId = emailId;
        this.studId = studId;
    }
    public void showAll(){
        System.out.println("student name"+name);
        System.out.println("phone no"+phoneNo);
        return;
    }
    @Override
    public String toString(){
        return "student name:"+name+",phoneno:"+phoneNo+",emailId:"+emailId+",studId:"+studId;
    }
}
