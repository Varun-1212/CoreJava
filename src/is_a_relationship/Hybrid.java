package is_a_relationship;

class Person
{
	String name;
	Person(String name)
	{
		this.name=name;
	}
	public void PersonDetails()
	{
		System.out.println("Name : "+name);
		System.out.println("----------");
	}
}
 
class Student1 extends Person
{
	String subject="Java";
	Student1(String name)
	{
		super(name);
		
	}
	public void studentDetails()
	{
		System.out.println("Name : "+name);
		System.out.println("Subject : "+subject);
		System.out.println("----------");
	}
	
	
}

class Engineer extends Person
{
String branch;
Engineer(String name,String branch)
{
	super(name);
	this.branch=branch;
}
public void engineerDetails()
{
	System.out.println("Name : "+name);
	System.out.println("branch : "+branch);
	System.out.println("----------");
}

}

class Studentdetails extends Student1
{
	int rollno;
	Studentdetails(String name,int rollno)
	{
		super(name);
		this.rollno=rollno;
		
	}
	public void studentDetailsDet()
	{
		System.out.println("Name : "+name);
		System.out.println("Subject : "+subject);
		System.out.println("RollNo : "+rollno);
		System.out.println("----------");
	}
}
public class Hybrid {
	public static void main(String[] args) {
		

		
		Studentdetails sd=new Studentdetails("Praveen", 101);
		sd.studentDetailsDet();
		
		
	
		
		
	}

}
