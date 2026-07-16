package com.cl.service;

import com.cl.model.Employee;

import java.util.List;

public interface EmployeeService {


    // ================= CRUD OPERATIONS =================

    void addEmployee(Employee employee);


    void displayEmployees();


    Employee searchEmployee(int empId);


    void updateSalary(int empId, double salary);


    void updateEmployee(int empId, Employee employee);


    void deleteEmployee(int empId);



    // ================= BASIC OPERATIONS =================

    int totalEmployees();


    boolean employeeExists(String name);



    // ================= SALARY OPERATIONS =================

    Employee highestSalaryEmployee();


    Employee lowestSalaryEmployee();


    double averageSalary();


    void salaryGreaterThan(double amount);


    void aboveAverageSalaryEmployees();


    void salaryBetween(double min, double max);


    void topThreeHighestSalary();


    void secondHighestSalaryEmployee();


    void sameSalaryEmployees();



    // ================= EXPERIENCE OPERATIONS =================

    void experiencedEmployees();


    void aboveAverageExperienceEmployees();


    void maximumExperienceEmployees();



    // ================= DEPARTMENT OPERATIONS =================

    void javaEmployees();


    void departmentWiseCount();


    void groupByDepartment();


    void departmentPercentage();


    void renameDepartment(
            String oldDepartment,
            String newDepartment
    );



    // ================= SORTING OPERATIONS =================

    void sortBySalaryAscending();


    void sortBySalaryDescending();


    void sortByName();


    void sortByExperience();


    void directoryByDepartment();



    // ================= EMPLOYEE FILTERING =================

    void gmailUsers();


    void namesStartsWithA();


    void partialSearch(String keyword);


    void palindromeEmployees();


    void promotionEligibleEmployees();



    // ================= COLLECTION OPERATIONS =================

    void removeDuplicateEmployees();


    void reverseDisplay();


    void mergeEmployeeList(List<Employee> employees);


    void pagination(int pageSize);



    // ================= UPDATE OPERATIONS =================

    void replaceEmployee(
            int empId,
            Employee employee
    );



    // ================= REPORTING =================

    void salaryReport();

}