package com.suriyalingam.assignment;

import com.suriyalingam.assignment.employee.Developer;
import com.suriyalingam.assignment.employee.Employee;


public class AssignmentMain {

	public static void main(String[] args) {
		Employee em=new Employee();
		Developer dv=new Developer();
		System.out.println(em.getName());
		System.out.println(em.getEmployeeId());
		System.out.println(em.getSalary());

	}

}

