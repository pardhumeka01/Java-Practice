package Day05;

import java.util.Scanner;

public class StudentResult {

    // Validate marks
    static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }

    // Calculate total
    static int calculateTotal(int a, int b, int c) {
        return a + b + c;
    }

    // Calculate average
    static double calculateAverage(int total) {
        return total / 3.0;
    }

    // Determine grade
    static String calculateGrade(double average) {
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else if (average >= 35) {
            return "E";
        } else {
            return "F";
        }
    }

    // Check passing conditions
    static boolean isPassed(int a, int b, int c) {
        return a >= 35 && b >= 35 && c >= 35;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter Java marks: ");
        int java = sc.nextInt();

        System.out.print("Enter SQL marks: ");
        int sql = sc.nextInt();

        System.out.print("Enter Python marks: ");
        int python = sc.nextInt();

        // Validate marks
        boolean validJava = isValidMarks(java);
        boolean validSql = isValidMarks(sql);
        boolean validPython = isValidMarks(python);

        if (validJava && validSql && validPython) {

            int total = calculateTotal(java, sql, python);
            double average = calculateAverage(total);
            boolean passed = isPassed(java, sql, python);

            String grade;
            String result;

            if (passed) {
                grade = calculateGrade(average);
                result = "PASS";
            } else {
                grade = "F";
                result = "FAIL";
            }

            // Display student report
            System.out.println("\n------ STUDENT REPORT ------");
            System.out.println("Name    : " + name);
            System.out.println("Total   : " + total + "/300");
            System.out.printf("Average : %.2f%n", average);
            System.out.println("Grade   : " + grade);
            System.out.println("Result  : " + result);
            System.out.println("----------------------------");

        } else {
            System.out.println("Invalid marks! Enter marks between 0 and 100.");
        }

        sc.close();
    }
}