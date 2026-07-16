package com.cl.util;

import com.cl.model.Employee;

import java.util.List;
import java.util.regex.Pattern;

public final class EmployeeValidator {

    // Regular expression for email validation
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private EmployeeValidator() {
        // Prevent object creation
    }

    /**
     * Validate Employee Name
     */
    public static boolean isValidName(String name) {

        return name != null
                && !name.trim().isEmpty()
                && name.matches("[A-Za-z ]+");
    }

    /**
     * Validate Department
     */
    public static boolean isValidDepartment(String department) {

        return department != null
                && !department.trim().isEmpty();
    }

    /**
     * Validate Salary
     */
    public static boolean isValidSalary(double salary) {

        return salary > 0;
    }

    /**
     * Validate Experience
     */
    public static boolean isValidExperience(int experience) {

        return experience >= 0;
    }

    /**
     * Validate Email
     */
    public static boolean isValidEmail(String email) {

        return email != null
                && Pattern.matches(EMAIL_REGEX, email);
    }

    /**
     * Check Duplicate Employee ID
     */
    public static boolean isDuplicateId(List<Employee> employees, int empId) {

        for (Employee employee : employees) {

            if (employee.getEmpId() == empId) {
                return true;
            }

        }

        return false;
    }

}