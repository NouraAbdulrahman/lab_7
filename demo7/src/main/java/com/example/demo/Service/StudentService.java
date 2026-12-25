package com.example.demo.Service;

import com.example.demo.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Add student
    public boolean addStudent(Student student) {

        for (Student s : students) {
            if (s.getID().equals(student.getID())) {
                return false;
            }
        }

        students.add(student);
        return true;
    }

    // Update student
    public boolean updateStudent(String ID, Student student) {

        for (Student s : students) {

            if (s.getID().equals(ID)) {

                s.setName(student.getName());
                s.setAge(student.getAge());
                s.setMajor(student.getMajor());
                s.setGPA(student.getGPA());

                return true;
            }
        }

        return false;
    }

    // Delete student
    public boolean deleteStudent(String ID) {

        for (Student s : students) {

            if (s.getID().equals(ID)) {
                students.remove(s);
                return true;
            }
        }

        return false;
    }

    // Logic 1: Get excellent students (GPA >= 4.5)
    public ArrayList<Student> getExcellentStudents() {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getGPA() >= 4.5) {
                result.add(s);
            }
        }

        return result;
    }

    // Logic 2: Get students by major
    public ArrayList<Student> getStudentsByMajor(String major) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }

        return result;
    }
}

