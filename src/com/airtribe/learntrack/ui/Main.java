package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. Enroll Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("First Name: ");
                        String fn = sc.next();

                        System.out.print("Last Name: ");
                        String ln = sc.next();

                        System.out.print("Email: ");
                        String email = sc.next();

                        System.out.print("Batch: ");
                        String batch = sc.next();

                        Student s = new Student(
                                IdGenerator.getStudentId(),
                                fn, ln, email, batch
                        );

                        studentService.addStudent(s);
                        System.out.println("Student Added!");
                        break;

                    case 2:
                        for (Student st : studentService.getAllStudents()) {
                            System.out.println(st.getId() + " - " + st.getDisplayName());
                        }
                        break;

                    case 3:
                        System.out.print("Course Name: ");
                        String name = sc.next();

                        Course c = new Course(
                                IdGenerator.getCourseId(),
                                name, "Basic Course", 4
                        );

                        courseService.addCourse(c);
                        System.out.println("Course Added!");
                        break;

                    case 4:
                        System.out.print("Student ID : ");
                        int sid = sc.nextInt();

                        System.out.print("Course ID: ");
                        int cid = sc.nextInt();

                        Enrollment e = new Enrollment(
                                IdGenerator.getEnrollmentId(),
                                sid, cid
                        );

                        enrollmentService.enrollStudent(e);
                        System.out.println("Enrollment Done!");
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Invalid Option");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}