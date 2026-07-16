package com.cl.model;

import java.util.Objects;

public class Employee {

    private int empId;
    private String name;
    private String department;
    private double salary;
    private int experience;
    private String email;

    // Default Constructor
    public Employee() {
    }

    // Parameterized Constructor
    public Employee(int empId, String name, String department,
                    double salary, int experience, String email) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.experience = experience;
        this.email = email;
    }

    // Getters and Setters

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Equals based on Employee ID

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Employee employee = (Employee) obj;

        return empId == employee.empId;
    }

    // HashCode

    @Override
    public int hashCode() {
        return Objects.hash(empId);
    }

    // toString()

    @Override
    public String toString() {

        return String.format(
                "%-6d %-15s %-15s %-12.2f %-12d %-25s",
                empId,
                name,
                department,
                salary,
                experience,
                email
        );
    }
}