package encapsulation;

public class Student {
	private String name;
	private int marks;
	
	public void setname(String name)
	{
		this.name=name;
	}
	
	public void setmarks(int marks) {
		if(marks>0) {
			this.marks=marks;
		}
		else {
			System.out.println("Enter positive marks");
		}
	}
	
	public String getname()
	{
		return name;
	}
	
	public int getmarks()
	{
		return marks;
	}

}
