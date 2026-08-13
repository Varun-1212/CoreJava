package encapsulation;

public class Employe {
	private String name;
	private int salary;
	
	public void setname(String name)
	{
		this.name=name;
	}
	
	public void setsalary(int salary) {
		if(salary>0) {
			this.salary=salary;
			if(salary>25000)
			{
				this.salary=salary+(salary/100)*10;
			}
		}
		else {
			System.out.println("Enter positive salary");
		}
	}
	
	public String getname()
	{
		return name;
	}
	
	public int getsalary()
	{
		return salary;
	}

}