package com.cl.util;

import com.cl.model.Employee;

import java.util.ArrayList;
import java.util.List;

public final class SampleData {

    private SampleData() {
        // Prevent object creation
    }


    /**
     * Creates initial employee list.
     *
     * This method loads sample employees
     * required for testing the application.
     */
    public static List<Employee> loadEmployees() {

        List<Employee> employees = new ArrayList<>();

        employees.add(
                new Employee(
                        101,
                        "Rahul",
                        "Java",
                        85000,
                        6,
                        "rahul@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        102,
                        "Sneha",
                        "Testing",
                        65000,
                        4,
                        "sneha@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        103,
                        "Arjun",
                        "Angular",
                        92000,
                        8,
                        "arjun@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        104,
                        "Meena",
                        "Java",
                        72000,
                        5,
                        "meena@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        105,
                        "Priya",
                        "DevOps",
                        98000,
                        10,
                        "priya@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        106,
                        "Karan",
                        "Java",
                        88000,
                        7,
                        "karan@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        107,
                        "Anita",
                        "Testing",
                        70000,
                        3,
                        "anita@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        108,
                        "Vijay",
                        "DevOps",
                        95000,
                        9,
                        "vijay@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        109,
                        "Amit",
                        "Angular",
                        78000,
                        5,
                        "amit@gmail.com"
                )
        );


        employees.add(
                new Employee(
                        110,
                        "Neha",
                        "Java",
                        82000,
                        6,
                        "neha@gmail.com"
                )
        );


        return employees;
    }
}