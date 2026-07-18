package application;

public class Student {

    private String rollNo;
    private String name;
    private String department;
    private String semester;
    private String grade;
    private String email;
    private String phone;

    public Student() {
    }

    public Student(String rollNo,
                   String name,
                   String department,
                   String semester,
                   String grade,
                   String email,
                   String phone) {

        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.semester = semester;
        this.grade = grade;
        this.email = email;
        this.phone = phone;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return rollNo + "," +
               name + "," +
               department + "," +
               semester + "," +
               grade + "," +
               email + "," +
               phone;
    }
}