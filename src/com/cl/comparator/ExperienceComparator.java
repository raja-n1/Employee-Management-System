package com.cl.comparator;

import com.cl.model.Employee;

import java.util.Comparator;

public class ExperienceComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee emp1, Employee emp2) {
        return Integer.compare(emp1.getExperience(), emp2.getExperience());
    }
}