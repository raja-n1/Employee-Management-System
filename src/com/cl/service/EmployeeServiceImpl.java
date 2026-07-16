package com.cl.service;

import com.cl.comparator.DepartmentNameComparator;
import com.cl.comparator.ExperienceComparator;
import com.cl.comparator.NameComparator;
import com.cl.comparator.SalaryAscendingComparator;
import com.cl.comparator.SalaryDescendingComparator;
import com.cl.exception.EmployeeNotFoundException;
import com.cl.model.Employee;
import com.cl.util.ConsolePrinter;
import com.cl.util.EmployeeValidator;

import java.util.*;
import java.util.stream.Collectors;


public class EmployeeServiceImpl implements EmployeeService {


    private final List<Employee> employees;


    // Constructor

    public EmployeeServiceImpl(List<Employee> employees) {

        this.employees = new ArrayList<>(employees);
    }



    // ================= ADD EMPLOYEE =================

    @Override
    public void addEmployee(Employee employee) {


        if(EmployeeValidator.isDuplicateId(
                employees,
                employee.getEmpId()
        )) {

            System.out.println(
                    "Employee ID already exists."
            );

            return;
        }


        employees.add(employee);

        System.out.println(
                "Employee added successfully."
        );
    }





    // ================= DISPLAY EMPLOYEES =================

    @Override
    public void displayEmployees() {

        ConsolePrinter.printEmployees(employees);
    }





    // ================= SEARCH EMPLOYEE =================

    @Override
    public Employee searchEmployee(int empId) {


        for(Employee employee : employees) {


            if(employee.getEmpId() == empId) {

                return employee;
            }
        }


        throw new EmployeeNotFoundException(
                "Employee with ID "
                        + empId
                        + " not found."
        );
    }






    // ================= UPDATE SALARY =================

    @Override
    public void updateSalary(
            int empId,
            double salary
    ) {


        Employee employee =
                searchEmployee(empId);



        if(EmployeeValidator.isValidSalary(salary)) {

            employee.setSalary(salary);


            System.out.println(
                    "Salary updated successfully."
            );

        }
        else {

            System.out.println(
                    "Invalid salary."
            );
        }

    }





    // ================= UPDATE EMPLOYEE =================

    @Override
    public void updateEmployee(
            int empId,
            Employee updatedEmployee
    ) {


        Employee oldEmployee =
                searchEmployee(empId);



        oldEmployee.setName(
                updatedEmployee.getName()
        );


        oldEmployee.setDepartment(
                updatedEmployee.getDepartment()
        );


        oldEmployee.setSalary(
                updatedEmployee.getSalary()
        );


        oldEmployee.setExperience(
                updatedEmployee.getExperience()
        );


        oldEmployee.setEmail(
                updatedEmployee.getEmail()
        );


        System.out.println(
                "Employee updated successfully."
        );

    }





    // ================= DELETE EMPLOYEE =================

    @Override
    public void deleteEmployee(int empId) {


        Employee employee =
                searchEmployee(empId);



        employees.remove(employee);



        System.out.println(
                "Employee deleted successfully."
        );

    }





    // ================= TOTAL EMPLOYEES =================

    @Override
    public int totalEmployees() {


        return employees.size();

    }





    // ================= CHECK EMPLOYEE EXISTS =================

    @Override
    public boolean employeeExists(String name) {


        for(Employee employee : employees) {


            if(employee.getName()
                    .equalsIgnoreCase(name)) {

                return true;
            }
        }


        return false;

    }

// ================= HIGHEST SALARY EMPLOYEE =================

    @Override
    public Employee highestSalaryEmployee() {

        if (employees.isEmpty()) {
            throw new EmployeeNotFoundException(
                    "No employees available."
            );
        }


        Employee highest = employees.get(0);


        for (Employee employee : employees) {

            if (employee.getSalary() > highest.getSalary()) {

                highest = employee;
            }
        }


        return highest;
    }





// ================= LOWEST SALARY EMPLOYEE =================

    @Override
    public Employee lowestSalaryEmployee() {


        if (employees.isEmpty()) {

            throw new EmployeeNotFoundException(
                    "No employees available."
            );
        }



        Employee lowest = employees.get(0);



        for (Employee employee : employees) {


            if (employee.getSalary() < lowest.getSalary()) {

                lowest = employee;
            }

        }


        return lowest;

    }





// ================= AVERAGE SALARY =================

    @Override
    public double averageSalary() {


        if(employees.isEmpty()) {

            return 0;
        }



        double total = 0;



        for(Employee employee : employees) {

            total += employee.getSalary();

        }



        return total / employees.size();

    }





// ================= SALARY GREATER THAN =================

    @Override
    public void salaryGreaterThan(double amount) {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getSalary() > amount)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }






// ================= ABOVE AVERAGE SALARY =================

    @Override
    public void aboveAverageSalaryEmployees() {


        double average =
                averageSalary();



        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getSalary() > average)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }





// ================= SALARY BETWEEN RANGE =================

    @Override
    public void salaryBetween(
            double min,
            double max
    ) {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getSalary() >= min
                                        &&
                                        employee.getSalary() <= max)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }






// ================= TOP 3 HIGHEST SALARY =================

    @Override
    public void topThreeHighestSalary() {


        List<Employee> result =
                employees.stream()
                        .sorted(
                                new SalaryDescendingComparator()
                        )
                        .limit(3)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }






// ================= SECOND HIGHEST SALARY =================

    @Override
    public void secondHighestSalaryEmployee() {


        Employee employee =
                employees.stream()
                        .sorted(
                                new SalaryDescendingComparator()
                        )
                        .skip(1)
                        .findFirst()
                        .orElseThrow(
                                () -> new EmployeeNotFoundException(
                                        "Second highest salary employee not found."
                                )
                        );



        ConsolePrinter.printEmployee(employee);

    }






// ================= SAME SALARY EMPLOYEES =================

    @Override
    public void sameSalaryEmployees() {


        Map<Double,List<Employee>> salaryMap =
                employees.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Employee::getSalary
                                )
                        );



        List<Employee> duplicateSalaryEmployees =
                salaryMap.values()
                        .stream()
                        .filter(list -> list.size() > 1)
                        .flatMap(List::stream)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(
                duplicateSalaryEmployees
        );

    }







// ================= SALARY REPORT =================

    @Override
    public void salaryReport() {


        double totalSalary =
                employees.stream()
                        .mapToDouble(Employee::getSalary)
                        .sum();



        double average =
                averageSalary();



        Employee highest =
                highestSalaryEmployee();



        Employee lowest =
                lowestSalaryEmployee();



        System.out.println(
                "\n========== SALARY REPORT =========="
        );


        System.out.println(
                "Total Salary : " + totalSalary
        );


        System.out.println(
                "Average Salary : " + average
        );


        System.out.println(
                "Highest Salary Employee : "
                        + highest.getName()
                        + " - "
                        + highest.getSalary()
        );


        System.out.println(
                "Lowest Salary Employee : "
                        + lowest.getName()
                        + " - "
                        + lowest.getSalary()
        );


        System.out.println(
                "==================================="
        );

    }

// ================= JAVA DEPARTMENT EMPLOYEES =================

    @Override
    public void javaEmployees() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getDepartment()
                                        .equalsIgnoreCase("Java"))
                        .collect(Collectors.toList());


        ConsolePrinter.printEmployees(result);

    }






// ================= EXPERIENCE GREATER THAN 5 =================

    @Override
    public void experiencedEmployees() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getExperience() > 5)
                        .collect(Collectors.toList());


        ConsolePrinter.printEmployees(result);

    }







// ================= MAXIMUM EXPERIENCE EMPLOYEES =================

    @Override
    public void maximumExperienceEmployees() {


        int maxExperience =
                employees.stream()
                        .mapToInt(Employee::getExperience)
                        .max()
                        .orElse(0);



        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getExperience()
                                        == maxExperience)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }







// ================= ABOVE AVERAGE EXPERIENCE =================

    @Override
    public void aboveAverageExperienceEmployees() {


        double averageExperience =
                employees.stream()
                        .mapToInt(Employee::getExperience)
                        .average()
                        .orElse(0);



        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getExperience()
                                        > averageExperience)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }







// ================= PROMOTION ELIGIBLE EMPLOYEES =================

    @Override
    public void promotionEligibleEmployees() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getExperience() >= 5
                                        &&
                                        employee.getSalary() < 90000)
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }


// ================= SORT BY SALARY ASCENDING =================

    @Override
    public void sortBySalaryAscending() {


        List<Employee> sortedEmployees =
                new ArrayList<>(employees);



        sortedEmployees.sort(
                new SalaryAscendingComparator()
        );



        ConsolePrinter.printEmployees(
                sortedEmployees
        );

    }







// ================= SORT BY SALARY DESCENDING =================

    @Override
    public void sortBySalaryDescending() {


        List<Employee> sortedEmployees =
                new ArrayList<>(employees);



        sortedEmployees.sort(
                new SalaryDescendingComparator()
        );



        ConsolePrinter.printEmployees(
                sortedEmployees
        );

    }







// ================= SORT BY NAME =================

    @Override
    public void sortByName() {


        List<Employee> sortedEmployees =
                new ArrayList<>(employees);



        sortedEmployees.sort(
                new NameComparator()
        );



        ConsolePrinter.printEmployees(
                sortedEmployees
        );

    }







// ================= SORT BY EXPERIENCE =================

    @Override
    public void sortByExperience() {


        List<Employee> sortedEmployees =
                new ArrayList<>(employees);



        sortedEmployees.sort(
                new ExperienceComparator()
        );



        ConsolePrinter.printEmployees(
                sortedEmployees
        );

    }







// ================= DIRECTORY BY DEPARTMENT THEN NAME =================

    @Override
    public void directoryByDepartment() {


        List<Employee> sortedEmployees =
                new ArrayList<>(employees);



        sortedEmployees.sort(
                new DepartmentNameComparator()
        );



        ConsolePrinter.printEmployees(
                sortedEmployees
        );

    }



// ================= DEPARTMENT WISE COUNT =================

    @Override
    public void departmentWiseCount() {


        Map<String, Long> departmentCount =
                employees.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Employee::getDepartment,
                                        Collectors.counting()
                                )
                        );


        System.out.println(
                "\n===== DEPARTMENT WISE EMPLOYEE COUNT ====="
        );


        departmentCount.forEach(
                (department, count) ->
                        System.out.println(
                                department
                                        + " : "
                                        + count
                        )
        );

    }







// ================= RENAME DEPARTMENT =================

    @Override
    public void renameDepartment(
            String oldDepartment,
            String newDepartment
    ) {


        employees.stream()
                .filter(employee ->
                        employee.getDepartment()
                                .equalsIgnoreCase(oldDepartment))
                .forEach(employee ->
                        employee.setDepartment(newDepartment)
                );


        System.out.println(
                "Department renamed successfully."
        );

    }







// ================= GROUP EMPLOYEES BY DEPARTMENT =================

    @Override
    public void groupByDepartment() {


        Map<String, List<Employee>> groupedEmployees =
                employees.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Employee::getDepartment
                                )
                        );



        System.out.println(
                "\n===== EMPLOYEES GROUPED BY DEPARTMENT ====="
        );



        groupedEmployees.forEach(
                (department, employeeList) -> {


                    System.out.println(
                            "\nDepartment : "
                                    + department
                    );


                    ConsolePrinter.printEmployees(
                            employeeList
                    );

                }
        );

    }







// ================= DEPARTMENT PERCENTAGE =================

    @Override
    public void departmentPercentage() {


        Map<String, Long> departmentCount =
                employees.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Employee::getDepartment,
                                        Collectors.counting()
                                )
                        );



        int totalEmployees =
                employees.size();



        System.out.println(
                "\n===== DEPARTMENT PERCENTAGE ====="
        );



        departmentCount.forEach(
                (department, count) -> {


                    double percentage =
                            (count * 100.0)
                                    / totalEmployees;



                    System.out.printf(
                            "%s : %.2f%%%n",
                            department,
                            percentage
                    );

                }
        );

    }


// ================= REMOVE DUPLICATE EMPLOYEES =================

    @Override
    public void removeDuplicateEmployees() {


        Map<Integer, Employee> employeeMap =
                new LinkedHashMap<>();


        for(Employee employee : employees) {

            employeeMap.put(
                    employee.getEmpId(),
                    employee
            );

        }



        employees.clear();


        employees.addAll(
                employeeMap.values()
        );



        System.out.println(
                "Duplicate employees removed successfully."
        );

    }







// ================= GMAIL USERS =================

    @Override
    public void gmailUsers() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getEmail()
                                        .toLowerCase()
                                        .endsWith("@gmail.com"))
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }







// ================= NAMES STARTING WITH A =================

    @Override
    public void namesStartsWithA() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getName()
                                        .toUpperCase()
                                        .startsWith("A"))
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }







// ================= REVERSE DISPLAY =================

    @Override
    public void reverseDisplay() {


        ListIterator<Employee> iterator =
                employees.listIterator(
                        employees.size()
                );


        System.out.println(
                "\n===== REVERSE EMPLOYEE LIST ====="
        );


        List<Employee> reverseList =
                new ArrayList<>();


        while(iterator.hasPrevious()) {

            reverseList.add(
                    iterator.previous()
            );

        }



        ConsolePrinter.printEmployees(
                reverseList
        );

    }







// ================= MERGE EMPLOYEE LIST =================

    @Override
    public void mergeEmployeeList(
            List<Employee> newEmployees
    ) {


        Map<Integer, Employee> employeeMap =
                new LinkedHashMap<>();


        for(Employee employee : employees) {

            employeeMap.put(
                    employee.getEmpId(),
                    employee
            );
        }



        for(Employee employee : newEmployees) {

            employeeMap.put(
                    employee.getEmpId(),
                    employee
            );
        }



        employees.clear();


        employees.addAll(
                employeeMap.values()
        );



        System.out.println(
                "Employee lists merged successfully."
        );

    }







// ================= PALINDROME NAMES =================

    @Override
    public void palindromeEmployees() {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                isPalindrome(
                                        employee.getName()
                                ))
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }





    private boolean isPalindrome(String name) {


        String reverse =
                new StringBuilder(name)
                        .reverse()
                        .toString();



        return name.equalsIgnoreCase(reverse);

    }







// ================= PARTIAL NAME SEARCH =================

    @Override
    public void partialSearch(
            String keyword
    ) {


        List<Employee> result =
                employees.stream()
                        .filter(employee ->
                                employee.getName()
                                        .toLowerCase()
                                        .contains(
                                                keyword.toLowerCase()
                                        ))
                        .collect(Collectors.toList());



        ConsolePrinter.printEmployees(result);

    }







// ================= PAGINATION =================

    @Override
    public void pagination(
            int pageSize
    ) {


        int totalEmployees =
                employees.size();



        int totalPages =
                (int)Math.ceil(
                        (double)totalEmployees
                                /
                                pageSize
                );



        Scanner scanner =
                new Scanner(System.in);



        System.out.println(
                "Total Pages : "
                        + totalPages
        );



        System.out.print(
                "Enter page number : "
        );



        int pageNumber =
                scanner.nextInt();



        if(pageNumber < 1 ||
                pageNumber > totalPages) {

            System.out.println(
                    "Invalid page number."
            );

            return;
        }



        int start =
                (pageNumber - 1)
                        *
                        pageSize;



        int end =
                Math.min(
                        start + pageSize,
                        totalEmployees
                );



        List<Employee> page =
                employees.subList(
                        start,
                        end
                );



        ConsolePrinter.printEmployees(page);

    }

    @Override
    public void replaceEmployee(int empId, Employee employee) {

    }

}