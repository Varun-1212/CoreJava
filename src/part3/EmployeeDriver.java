package part3;

class Employee {
	int eid;
	double sal;
	char gender;

	Employee(int eid,double sal,char gender) {
		this.eid = eid;
		this.sal=sal;
		this.gender=gender;
	}
	@Override
	public String toString() {
		
		return "Eid:"+eid+"\nSalary:"+sal+"\nGender:"+gender+"\n";
	}
	@Override
	public boolean equals(Object o) {
		Employee e=(Employee)o;
		if(this.eid==e.eid&&this.sal==e.sal&&this.gender==e.gender)
		{
			return true;
		}
		else {
			return false;
		}
	}
	
}

public class EmployeeDriver {
	public static void main(String[] args) {
		Employee e1=new Employee(101,1000.0,'M');
		Employee e2=new Employee(101,1000.0,'M');
		Employee e3=new Employee(102,2000.0,'M');
		System.out.println(e1==e2);
		System.out.println(e1.equals(e2));
		
	}
}
