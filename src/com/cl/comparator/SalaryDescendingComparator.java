package com.cl.comparator;

import com.cl.model.Employee;

import java.util.Comparator;

public class SalaryDescendingComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee emp1, Employee emp2) {
        return Double.compare(emp2.getSalary(), emp1.getSalary());
    }
}