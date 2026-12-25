package com.example.demo.Service;

import com.example.demo.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseServise {
        ArrayList<Course> courses = new ArrayList<>();

        // Get all courses
        public ArrayList<Course> getAllCourses() {
            return courses;
        }

        // Add course
        public boolean addCourse(Course course) {

            for (Course c : courses) {

                if (c.getID().equals(course.getID())) {
                    return false;
                }
            }

            courses.add(course);
            return true;
        }

        // Update course
        public boolean updateCourse(String ID, Course course) {

            for (Course c : courses) {

                if (c.getID().equals(ID)) {

                    c.setTitle(course.getTitle());
                    c.setInstructor(course.getInstructor());
                    c.setHours(course.getHours());
                    c.setAvailable(course.getAvailable());

                    return true;
                }
            }

            return false;
        }

        // Delete course
        public boolean deleteCourse(String ID) {

            for (Course c : courses) {

                if (c.getID().equals(ID)) {
                    courses.remove(c);
                    return true;
                }
            }

            return false;
        }

        // Logic 1: Get available courses
        public ArrayList<Course> getAvailableCourses() {

            ArrayList<Course> result = new ArrayList<>();

            for (Course c : courses) {

                if (c.getAvailable()) {
                    result.add(c);
                }
            }

            return result;
        }

        // Logic 2: Get courses with hours greater than input
        public ArrayList<Course> getCoursesByHours(int hours) {

            ArrayList<Course> result = new ArrayList<>();

            for (Course c : courses) {

                if (c.getHours() > hours) {
                    result.add(c);
                }
            }

            return result;
        }
    }
