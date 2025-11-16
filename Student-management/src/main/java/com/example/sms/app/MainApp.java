package com.example.sms.app;

import com.example.sms.dao.StudentDAO;
import com.example.sms.dao.StudentDAOImpl;
import com.example.sms.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAOImpl();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addStudent();
                case "2" -> listStudents();
                case "3" -> findStudent();
                case "4" -> updateStudent();
                case "5" -> deleteStudent();
                case "0" -> {
                    System.out.println("Exiting... goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management ===");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Find Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void addStudent() {
        try {
            System.out.print("First name: ");
            String fn = scanner.nextLine().trim();
            System.out.print("Last name: ");
            String ln = scanner.nextLine().trim();
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            System.out.print("Course: ");
            String course = scanner.nextLine().trim();

            if (fn.isEmpty() || ln.isEmpty() || email.isEmpty()) {
                System.out.println("First name, last name and email are required.");
                return;
            }

            Student s = new Student();
            s.setFirstName(fn);
            s.setLastName(ln);
            s.setEmail(email);
            s.setCourse(course);

            Student created = studentDAO.save(s);
            if (created != null) {
                System.out.println("Created: " + created);
            } else {
                System.out.println("Failed to create student.");
            }
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void listStudents() {
        try {
            List<Student> students = studentDAO.findAll();
            if (students.isEmpty()) {
                System.out.println("No students found.");
            } else {
                System.out.println("\n--- Students ---");
                for (Student s : students) {
                    System.out.println(s);
                }
            }
        } catch (Exception e) {
            System.out.println("Error listing students: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void findStudent() {
        try {
            Integer id = readInt("Enter ID: ");
            if (id == null) return;
            Optional<Student> opt = studentDAO.findById(id);
            if (opt.isPresent()) {
                System.out.println(opt.get());
            } else {
                System.out.println("Student not found.");
            }
        } catch (Exception e) {
            System.out.println("Error finding student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void updateStudent() {
        try {
            Integer id = readInt("Enter ID to update: ");
            if (id == null) return;

            Optional<Student> opt = studentDAO.findById(id);
            if (opt.isEmpty()) {
                System.out.println("Student not found.");
                return;
            }

            Student s = opt.get();
            System.out.print("First name (" + s.getFirstName() + "): ");
            String fn = scanner.nextLine().trim();
            if (!fn.isBlank()) s.setFirstName(fn);

            System.out.print("Last name (" + s.getLastName() + "): ");
            String ln = scanner.nextLine().trim();
            if (!ln.isBlank()) s.setLastName(ln);

            System.out.print("Email (" + s.getEmail() + "): ");
            String em = scanner.nextLine().trim();
            if (!em.isBlank()) s.setEmail(em);

            System.out.print("Course (" + s.getCourse() + "): ");
            String c = scanner.nextLine().trim();
            if (!c.isBlank()) s.setCourse(c);

            boolean ok = studentDAO.update(s);
            System.out.println(ok ? "Updated successfully." : "Update failed.");
        } catch (Exception e) {
            System.out.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void deleteStudent() {
        try {
            Integer id = readInt("Enter ID to delete: ");
            if (id == null) return;
            boolean ok = studentDAO.deleteById(id);
            System.out.println(ok ? "Deleted successfully." : "Delete failed.");
        } catch (Exception e) {
            System.out.println("Error deleting student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Cancelling operation.");
            return null;
        }
    }
}
