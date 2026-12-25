package com.example.demo.Service;

import com.example.demo.Model.Instructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class InstructorService {

        ArrayList<Instructor> instructors = new ArrayList<>();

        // Get all instructors
        public ArrayList<Instructor> getAllInstructors() {
            return instructors;
        }

        // Add instructor
        public boolean addInstructor(Instructor instructor) {

            for (Instructor i : instructors) {

                if (i.getID().equals(instructor.getID())) {
                    return false;
                }
            }

            instructors.add(instructor);
            return true;
        }

        // Update instructor
        public boolean updateInstructor(String ID, Instructor instructor) {

            for (Instructor i : instructors) {

                if (i.getID().equals(ID)) {

                    i.setName(instructor.getName());
                    i.setEmail(instructor.getEmail());
                    i.setSpecialization(instructor.getSpecialization());
                    i.setExperience(instructor.getExperience());

                    return true;
                }
            }

            return false;
        }

        // Delete instructor
        public boolean deleteInstructor(String ID) {

            for (Instructor i : instructors) {

                if (i.getID().equals(ID)) {
                    instructors.remove(i);
                    return true;
                }
            }

            return false;
        }

        // Logic 1: Get instructors by experience
        public ArrayList<Instructor> getInstructorsByExperience(int years) {

            ArrayList<Instructor> result = new ArrayList<>();

            for (Instructor i : instructors) {

                if (i.getExperience() > years) {
                    result.add(i);
                }
            }

            return result;
        }

        // Logic 2: Get instructors by specialization
        public ArrayList<Instructor> getInstructorsBySpecialization(
                String specialization) {

            ArrayList<Instructor> result = new ArrayList<>();

            for (Instructor i : instructors) {

                if (i.getSpecialization()
                        .equalsIgnoreCase(specialization)) {

                    result.add(i);
                }
            }

            return result;
        }
    }
