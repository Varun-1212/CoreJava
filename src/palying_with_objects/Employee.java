package palying_with_objects;

public class Employee {
	String name;
	int salary;
	
	Employee(String name,int salary)
	{
		this.name=name;
		this.salary=salary;
	}
	
	public static void highest1(Employee a,Employee b,Employee c)
	{
		if(a.salary>b.salary&&a.salary>c.salary)
		{
		System.out.println(a.name+" is having highest salary");
		}
		else if(b.salary>a.salary&&b.salary>c.salary)
		{
			System.out.println(b.name+" is having highest salary");
		}
		else
		{
			System.out.println(c.name+" is having highest salary");
		}
		
	
	}
	
public static void main(String[] args) {
	Employee e1=new Employee("Suresh", 8000);
	Employee e2=new Employee("Ramesh", 5000);
	Employee e3=new Employee("Nikhil", 3000);
	
	highest1(e1,e2,e3);
	
}
}
