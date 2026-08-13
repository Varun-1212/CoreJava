package constructoroverloading;

public class Employee {
	String name;
	int eid;
	double salary;
	
	Employee(String name)
	{
			this.name=name;
		
	}
	Employee(String name,int eid)
	{
		this.name=name;
		this.eid=eid;
	}
	Employee(String name,int eid,double salary)
	{
		this.name=name;
		this.eid=eid;
		this.salary=salary;	
	}
	public void details()
	{
		if(name!=null)  //not required
		{
		System.out.println(name);
		}
		if(eid!=0)
		{
			System.out.println(eid);
		}
		if(salary!=0.0)
		{
			System.out.println(salary);
		}
		System.out.println("------------");
			
	}
public static void main(String[] args) {
	Employee e1=new Employee("Ramesh");
	e1.details();
	Employee e2=new Employee("Suresh",102);
	e2.details();
	Employee e3=new Employee("Mahesh",103,1000.11);
	e3.details();
}
}
