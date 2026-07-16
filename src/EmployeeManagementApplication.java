//package com.cl.main;
//
//
import com.cl.handler.EmployeeHandler;
import com.cl.service.EmployeeService;
import com.cl.service.EmployeeServiceImpl;
import com.cl.util.SampleData;


public class EmployeeManagementApplication {


    public static void main(String[] args) {


        EmployeeService employeeService =
                new EmployeeServiceImpl(
                        SampleData.loadEmployees()
                );



        EmployeeHandler handler =
                new EmployeeHandler(
                        employeeService
                );



        handler.start();

    }

}