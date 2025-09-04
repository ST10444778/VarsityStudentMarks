/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
//
//Reference List
// 1. loch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
// 2. Farrell, J. (2023). Java Programming (10th ed.). Cengage Learning.
// 3. DeepSeek. (2024). DeepSeek Chat (Sep 4 version) 
//4. The Independent Institute of Education (The IIE). (2024). Varsity College


package com.mycompany.varsitysemestermarks2;

/**
 *
 * @author lab_services_student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class VarsitySemesterMarks2 {    //IIE VARSITY COLLEGE
    private static ArrayList<VarsityStudent> students = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {     //IIE VARSITY COLLEGE
        int choice;
        do {
            System.out.println("\n===== VARSITY SEMESTER MARKS 2 =====");
            System.out.println("1. Capture Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {    //IIE VARSITY COLLEGE
                case 1: captureStudent(); break;
                case 2: searchStudent(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: displayReport(); break;
                case 6: System.out.println("Exiting application..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    private static void captureStudent() {     //IIE VARSITY COLLEGE
        System.out.print("Enter student ID: ");  //print statement
        String id = input.nextLine();
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter number of subjects: ");
        int numSubjects = input.nextInt();
        int[] marks = new int[numSubjects];

        for (int i = 0; i < numSubjects; i++) {   //incrementing
            System.out.print("Enter mark for subject " + (i + 1) + ": ");
            marks[i] = input.nextInt();
        }
        input.nextLine();

        students.add(new VarsityStudent(id, name, marks));
        System.out.println("Student successfully captured!");
    }

    private static void searchStudent() {     //IIE VARSITY COLLEGE
        System.out.print("Enter student ID to search: ");
        String id = input.nextLine();
        for (VarsityStudent s : students) {
            if (s.getId().equals(id)) {
                System.out.println("Student found: " + s);
                return;
            }
        }
        System.out.println("No student found with ID " + id);
    }

    private static void updateStudent() {     //IIE VARSITY COLLEGE
        System.out.print("Enter student ID to update: ");
        String id = input.nextLine();
        for (VarsityStudent s : students) {
            if (s.getId().equals(id)) {
                System.out.println("Student found: " + s);
                System.out.print("Enter number of subjects: ");
                int numSubjects = input.nextInt();
                int[] marks = new int[numSubjects];

                for (int i = 0; i < numSubjects; i++) {
                    System.out.print("Enter new mark for subject " + (i + 1) + ": ");
                    marks[i] = input.nextInt();
                }
                input.nextLine();
                s.setMarks(marks);
                System.out.println("Student marks successfully updated!");
                return;
            }
        }
        System.out.println("No student found with ID " + id);
    }

    private static void deleteStudent() {    //IIE VARSITY COLLEGE
        System.out.print("Enter student ID to delete: ");
        String id = input.nextLine();
        for (VarsityStudent s : students) {
            if (s.getId().equals(id)) {
                System.out.print("Are you sure you want to delete this student? (Y/N): ");
                String confirm = input.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    students.remove(s);
                    System.out.println("Student deleted successfully.");
                } else {
                    System.out.println("Delete cancelled.");
                }
                return;
            }
        }
        System.out.println("No student found with ID " + id);
    }

    private static void displayReport() {      //IIE VARSITY COLLEGE
        if (students.isEmpty()) {
            System.out.println("No student data available.");
            return;
        }

        System.out.println("\n========== SEMESTER REPORT ==========");
        System.out.println("ID\tName\tAverage\tGrade");

        double totalAverage = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        VarsityStudent highestStudent = null;
        VarsityStudent lowestStudent = null;

        for (VarsityStudent s : students) {
            System.out.println(s);
            totalAverage += s.getAverage();

            if (s.getAverage() > highest) {
                highest = s.getAverage();
                highestStudent = s;
            }
            if (s.getAverage() < lowest) {
                lowest = s.getAverage();
                lowestStudent = s;
            }
        }

        double classAverage = totalAverage / students.size();    //IIE VARSITY COLLEGE
        System.out.println("===================================");
        System.out.printf("Class Average: %.2f\n", classAverage);
        System.out.println("Highest Average: " + highestStudent.getName() + " (" + highestStudent.getAverage() + ")");
        System.out.println("Lowest Average: " + lowestStudent.getName() + " (" + lowestStudent.getAverage() + ")");
    }
}
