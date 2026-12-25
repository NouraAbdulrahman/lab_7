package com.example.demo.Service;

import com.example.demo.Model.Enrollment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class EnrollmentService {

        ArrayList<Enrollment> enrollments = new ArrayList<>();

        // Get all enrollments
        public ArrayList<Enrollment> getAllEnrollments() {
            return enrollments;
        }

        // Add enrollment
        public boolean addEnrollment(Enrollment enrollment) {

            for (Enrollment e : enrollments) {

                if (e.getID().equals(enrollment.getID())) {
                    return false;
                }
            }

            enrollments.add(enrollment);
            return true;
        }

        // Update enrollment
        public boolean updateEnrollment(String ID, Enrollment enrollment) {

            for (Enrollment e : enrollments) {

                if (e.getID().equals(ID)) {

                    e.setStudentID(enrollment.getStudentID());
                    e.setCourseID(enrollment.getCourseID());
                    e.setStatus(enrollment.getStatus());
                    e.setGrade(enrollment.getGrade());

                    return true;
                }
            }

            return false;
        }

        // Delete enrollment
        public boolean deleteEnrollment(String ID) {

            for (Enrollment e : enrollments) {

                if (e.getID().equals(ID)) {
                    enrollments.remove(e);
                    return true;
                }
            }

            return false;
        }

        // Logic 1: Get enrollments by student ID
        public ArrayList<Enrollment> getEnrollmentsByStudent(
                String studentID) {

            ArrayList<Enrollment> result = new ArrayList<>();

            for (Enrollment e : enrollments) {

                if (e.getStudentID().equals(studentID)) {
                    result.add(e);
                }
            }

            return result;
        }

        // Logic 2: Get passed enrollments (Grade >= 60)
        public ArrayList<Enrollment> getPassedEnrollments() {

            ArrayList<Enrollment> result = new ArrayList<>();

            for (Enrollment e : enrollments) {

                if (e.getGrade() >= 60) {
                    result.add(e);
                }
            }

            return result;
        }
    }
