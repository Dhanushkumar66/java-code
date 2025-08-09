package FileHandling;

import java.io.Serializable;

public class Employee implements Serializable{
	int id;
	String name;
	int age;
	String dept;
	double salary;
	
	public Employee(int id,String name,int age,String dept,double salary) {
		super();
		this.id=id;
		this.name=name;
		this.age=age;
		this.dept=dept;
		this.salary=salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", dept=" + dept + ", salary=" + salary + "]";
	}
		
	}


