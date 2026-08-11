package com.shaninfotech.gitJavaApp.GitApp;

public class Employee {

	private int emp_id;
	private String emp_name;
	private double emp_sal;
	
	public Employee(int emp_id, String emp_name, double emp_sal) {
		super();
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		this.emp_sal = emp_sal;
	}

	public int getEmp_id() {
		return emp_id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public double getEmp_sal() {
		return emp_sal;
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", emp_sal=" + emp_sal + "]";
	}
	
	
}
