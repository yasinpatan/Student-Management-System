package service;

import model.Student;
import util.FileUtil;
import java.util.*;

public class StudentService {
    private List<Student> students;

    // add constructor
public StudentService() {
    students = FileUtil.loadStudents();
}
public void addStudent(Student s) {
    students.add(s);
    FileUtil.saveStudents(students);
}
//to view the students
public void viewStudents() {
    if (students.isEmpty()) {
        System.out.println("No records found");
        return;
    }

    for (Student s : students) {
        System.out.println(s.getId() + " " + s.getName() + " " + s.getMarks());
    }
}
//to search the students
public void searchStudent(int id) {
    for (Student s : students) {
        if (s.getId() == id) {
            System.out.println("Found: " + s.getName() + " " + s.getMarks());
            return;
        }
    }
    System.out.println("Student not found");
}
//to update the students
public void updateStudent(int id, String name, double marks) {
    for (Student s : students) {
        if (s.getId() == id) {
            s.setName(name);
            s.setMarks(marks);
            FileUtil.saveStudents(students);
            System.out.println("Updated successfully");
            return;
        }
    }
    System.out.println("Student not found");
}
//to delete the student
public void deleteStudent(int id) {
    students.removeIf(s -> s.getId() == id);
    FileUtil.saveStudents(students);
    System.out.println("Deleted successfully");
}
}