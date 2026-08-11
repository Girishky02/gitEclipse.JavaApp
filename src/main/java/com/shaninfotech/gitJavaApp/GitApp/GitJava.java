package com.shaninfotech.gitJavaApp.GitApp;

public class GitJava {

	public static void main(String [] args) {
		Employee e=new Employee(91,"Girish",540913.09);
		System.out.println(e.getEmp_id()+":"+e.getEmp_name()+":"+e.getEmp_sal());
	}
}
