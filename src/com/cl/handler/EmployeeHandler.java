package com.cl.handler;

import com.cl.exception.EmployeeNotFoundException;
import com.cl.model.Employee;
import com.cl.service.EmployeeService;

import java.util.Scanner;


public class EmployeeHandler {


    private final EmployeeService employeeService;

    private final Scanner scanner;



    public EmployeeHandler(EmployeeService employeeService) {

        this.employeeService = employeeService;
        this.scanner = new Scanner(System.in);

    }





    public void start() {


        int choice;


        do {


            displayMainMenu();


            System.out.print("Enter choice : ");

            choice = scanner.nextInt();



            try {


                switch(choice) {


                    case 1:
                        addEmployee();
                        break;


                    case 2:
                        employeeService.displayEmployees();
                        break;


                    case 3:
                        searchEmployee();
                        break;


                    case 4:
                        updateSalary();
                        break;


                    case 5:
                        deleteEmployee();
                        break;


                    case 6:
                        System.out.println(
                                employeeService.highestSalaryEmployee()
                        );
                        break;


                    case 7:
                        employeeService.experiencedEmployees();
                        break;


                    case 8:
                        employeeService.sortBySalaryAscending();
                        break;


                    case 9:
                        employeeService.sortByName();
                        break;


                    case 10:

                        System.out.println(
                                "Average Salary : "
                                        +
                                        employeeService.averageSalary()
                        );

                        break;


                    case 11:

                        advancedMenu();

                        break;



                    case 12:

                        System.out.println(
                                "Application Closed"
                        );

                        break;


                    default:

                        System.out.println(
                                "Invalid Choice"
                        );

                }



            }
            catch(EmployeeNotFoundException exception) {


                System.out.println(
                        exception.getMessage()
                );

            }


        }
        while(choice != 12);

    }







    private void displayMainMenu(){


        System.out.println(
                "\n========= EMPLOYEE MANAGEMENT SYSTEM ========="
        );


        System.out.println("1. Add Employee");

        System.out.println("2. Display Employees");

        System.out.println("3. Search Employee");

        System.out.println("4. Update Salary");

        System.out.println("5. Delete Employee");

        System.out.println("6. Highest Salary Employee");

        System.out.println("7. Experience > 5 Years");

        System.out.println("8. Sort By Salary");

        System.out.println("9. Sort By Name");

        System.out.println("10. Average Salary");

        System.out.println("11. Advanced Menu");

        System.out.println("12. Exit");


    }







    private void addEmployee(){


        System.out.print("Employee ID : ");

        int id=scanner.nextInt();


        scanner.nextLine();



        System.out.print("Name : ");

        String name=scanner.nextLine();



        System.out.print("Department : ");

        String dept=scanner.nextLine();



        System.out.print("Salary : ");

        double salary=scanner.nextDouble();



        System.out.print("Experience : ");

        int exp=scanner.nextInt();



        scanner.nextLine();



        System.out.print("Email : ");

        String email=scanner.nextLine();



        Employee employee =
                new Employee(
                        id,
                        name,
                        dept,
                        salary,
                        exp,
                        email
                );



        employeeService.addEmployee(employee);


    }







    private void searchEmployee(){


        System.out.print(
                "Enter Employee ID : "
        );


        int id=scanner.nextInt();


        Employee employee =
                employeeService.searchEmployee(id);


        System.out.println(employee);


    }







    private void updateSalary(){


        System.out.print(
                "Employee ID : "
        );


        int id=scanner.nextInt();



        System.out.print(
                "New Salary : "
        );


        double salary=scanner.nextDouble();



        employeeService.updateSalary(
                id,
                salary
        );

    }







    private void deleteEmployee(){


        System.out.print(
                "Employee ID : "
        );


        int id=scanner.nextInt();


        employeeService.deleteEmployee(id);


    }







    private void advancedMenu(){


        int choice;


        do{


            System.out.println(
                    "\n========= ADVANCED MENU ========="
            );


            System.out.println("1. Lowest Salary");

            System.out.println("2. Java Employees");

            System.out.println("3. Increase Java Salary");

            System.out.println("4. Salary Greater Than");

            System.out.println("5. Above Average Salary");

            System.out.println("6. Salary Between Range");

            System.out.println("7. Top 3 Salary");

            System.out.println("8. Second Highest Salary");

            System.out.println("9. Department Count");

            System.out.println("10. Group Department");

            System.out.println("11. Department Percentage");

            System.out.println("12. Rename Department");

            System.out.println("13. Sort Experience");

            System.out.println("14. Remove Duplicate");

            System.out.println("15. Gmail Users");

            System.out.println("16. Names Starting A");

            System.out.println("17. Reverse Display");

            System.out.println("18. Partial Search");

            System.out.println("19. Promotion Eligible");

            System.out.println("20. Salary Report");

            System.out.println("21. Pagination");

            System.out.println("22. Back");



            System.out.print(
                    "Choice : "
            );


            choice=scanner.nextInt();



            switch(choice){


                case 1:
                    System.out.println(
                            employeeService.lowestSalaryEmployee()
                    );
                    break;


                case 2:
                    employeeService.javaEmployees();
                    break;

                case 4:

                    System.out.print("Amount : ");

                    double amount=scanner.nextDouble();

                    employeeService.salaryGreaterThan(amount);

                    break;


                case 5:
                    employeeService.aboveAverageSalaryEmployees();
                    break;


                case 6:

                    System.out.print("Min : ");
                    double min=scanner.nextDouble();

                    System.out.print("Max : ");
                    double max=scanner.nextDouble();

                    employeeService.salaryBetween(min,max);

                    break;


                case 7:
                    employeeService.topThreeHighestSalary();
                    break;


                case 8:
                    employeeService.secondHighestSalaryEmployee();
                    break;


                case 9:
                    employeeService.departmentWiseCount();
                    break;


                case 10:
                    employeeService.groupByDepartment();
                    break;


                case 11:
                    employeeService.departmentPercentage();
                    break;


                case 12:

                    scanner.nextLine();

                    System.out.print("Old Department : ");
                    String oldDept=scanner.nextLine();


                    System.out.print("New Department : ");
                    String newDept=scanner.nextLine();


                    employeeService.renameDepartment(
                            oldDept,
                            newDept
                    );

                    break;


                case 13:
                    employeeService.sortByExperience();
                    break;


                case 14:
                    employeeService.removeDuplicateEmployees();
                    break;


                case 15:
                    employeeService.gmailUsers();
                    break;


                case 16:
                    employeeService.namesStartsWithA();
                    break;


                case 17:
                    employeeService.reverseDisplay();
                    break;


                case 18:

                    scanner.nextLine();

                    System.out.print("Keyword : ");

                    String keyword=scanner.nextLine();

                    employeeService.partialSearch(keyword);

                    break;


                case 19:
                    employeeService.promotionEligibleEmployees();
                    break;


                case 20:
                    employeeService.salaryReport();
                    break;


                case 21:

                    System.out.print(
                            "Page Size : "
                    );

                    int size=scanner.nextInt();

                    employeeService.pagination(size);

                    break;


                case 22:
                    break;


                default:
                    System.out.println("Invalid choice");

            }


        }
        while(choice!=22);


    }

}