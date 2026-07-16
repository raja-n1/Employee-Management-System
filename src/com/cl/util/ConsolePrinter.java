package com.cl.util;

import com.cl.model.Employee;

import java.util.List;

public final class ConsolePrinter {

    private ConsolePrinter() {
        // Prevent object creation
    }

    /**
     * Prints table header.
     */
    public static void printHeader() {

        System.out.println("-------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-8s %-15s %-15s %-12s %-12s %-30s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "SALARY",
                "EXPERIENCE",
                "EMAIL");
        System.out.println("-------------------------------------------------------------------------------------------------------------");
    }

    /**
     * Prints table footer.
     */
    public static void printFooter() {

        System.out.println("-------------------------------------------------------------------------------------------------------------");
    }

    /**
     * Prints a single employee.
     */
    public static void printEmployee(Employee employee) {

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        printHeader();
        System.out.println(employee);
        printFooter();
    }

    /**
     * Prints all employees.
     */
    public static void printEmployees(List<Employee> employees) {

        if (employees == null || employees.isEmpty()) {
            System.out.println("\nNo employees available.\n");
            return;
        }

        printHeader();

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        printFooter();
        System.out.println("Total Employees : " + employees.size());
    }

}