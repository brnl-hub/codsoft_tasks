package application;

import java.util.ArrayList;
import java.util.List;

public class StudentManagementSystem {

    private final List<Student> students;

    public StudentManagementSystem() {
        students = new ArrayList<>();
    }

    // Add Student
    public boolean addStudent(Student student) {

        if (searchStudent(student.getRollNo()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    // Update Student
    public boolean updateStudent(Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getRollNo()
                    .equals(updatedStudent.getRollNo())) {

                students.set(i, updatedStudent);
                return true;
            }
        }

        return false;
    }

    // Delete Student
    public boolean deleteStudent(String rollNo) {

        Student student = searchStudent(rollNo);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

    // Search Student
    public Student searchStudent(String rollNo) {

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(rollNo)) {
                return student;
            }

        }

        return null;
    }

    // Get All Students
    public List<Student> getStudents() {
        return students;
    }

    // Total Students
    public int getTotalStudents() {
        return students.size();
    }

    // Load Data
    public void loadStudents(List<Student> list) {

        students.clear();
        students.addAll(list);

    }

}