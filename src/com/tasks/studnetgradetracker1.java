package com.tasks;

import java.util.ArrayList;
import java.util.Scanner;

public class studnetgradetracker1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Double> studentGrades = new ArrayList<>();

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student and Grade");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter grade: ");
                    double grade = sc.nextDouble();

                    studentNames.add(name);
                    studentGrades.add(grade);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (studentGrades.isEmpty()) {
                        System.out.println("No student data found!");
                    } else {
                        displaySummary(studentNames, studentGrades);
                    }
                    break;

                case 3:
                    System.out.println("Exiting program... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again!");
            }
        }
    }

    public static void displaySummary(ArrayList<String> names, ArrayList<Double> grades) {
        System.out.println("\n===== SUMMARY REPORT =====");

        double total = 0;
        double highest = grades.get(0);
        double lowest = grades.get(0);
        int highestIndex = 0;
        int lowestIndex = 0;

        // Calculate totals + highest + lowest
        for (int i = 0; i < grades.size(); i++) {
            double g = grades.get(i);
            total += g;

            if (g > highest) {
                highest = g;
                highestIndex = i;
            }

            if (g < lowest) {
                lowest = g;
                lowestIndex = i;
            }
        }

        double average = total / grades.size();

        // Print all students
        System.out.println("\nList of Students and Grades:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i) + " - " + grades.get(i));
        }

        System.out.println("\nAverage Score: " + average);
        System.out.println("Highest Score: " + highest + " (" + names.get(highestIndex) + ")");
        System.out.println("Lowest Score : " + lowest + " (" + names.get(lowestIndex) + ")");
    }
}

