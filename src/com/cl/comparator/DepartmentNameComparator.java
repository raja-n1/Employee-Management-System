package com.cl.comparator;

import com.cl.model.Employee;

import java.util.Comparator;

public class DepartmentNameComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee emp1, Employee emp2) {

        int departmentComparison =
                emp1.getDepartment().compareToIgnoreCase(emp2.getDepartment());

        if (departmentComparison != 0) {
            return departmentComparison;
        }

        return emp1.getName().compareToIgnoreCase(emp2.getName());
    }
}