package Day05;

import java.util.Scanner;

public class EmployeeSalary {

    static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    static double calculateHRA(double salary) {
        return salary * 0.2;
    }

    static double calculateDA(double salary) {
        return salary * 0.1;
    }

    static double calculateGrossSalary(double basicSalary,
                                       double hra, double da) {
        return basicSalary + hra + da;
    }

    static double calculateBonus(double basicSalary) {
        if (basicSalary >= 50000) {
            return 5000;
        } else if (basicSalary >= 30000) {
            return 3000;
        } else {
            return 1000;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee name:");
        String name = sc.nextLine();

        System.out.println("Enter basic salary:");
        double basicSalary = sc.nextDouble();

        if (isValidSalary(basicSalary)) {

            double hra = calculateHRA(basicSalary);
            double da = calculateDA(basicSalary);

            double grossSalary =
                    calculateGrossSalary(basicSalary, hra, da);

            double bonus = calculateBonus(basicSalary);
            double finalSalary = grossSalary + bonus;

            System.out.println("-------------------------------");
            System.out.println("       EMPLOYEE REPORT         ");
            System.out.println("-------------------------------");
            System.out.println("Name         : " + name);
            System.out.println("Basic Salary : " + basicSalary);
            System.out.println("HRA          : " + hra);
            System.out.println("DA           : " + da);
            System.out.println("Gross Salary : " + grossSalary);
            System.out.println("Bonus        : " + bonus);
            System.out.println("Final Salary : " + finalSalary);
            System.out.println("-------------------------------");

        } else {
            System.out.println("Invalid salary");
        }

        sc.close();
    }
}