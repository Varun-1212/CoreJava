package is_a_relationship;

class College1
{
	String cname="CBIT";
	
	public void collegeDet()
	{
		System.out.println("College Name : "+cname);
		System.out.println("----------");
	}
}

class Student extends College1
{
	int rollno;
	Student(String cname,int rollno)
	{
		super();
		this.rollno=rollno;
	}
	public void studentDet()
	{
		System.out.println("College Name : "+cname);
		System.out.println("RollNo : "+rollno);
		System.out.println("-----------------");
	}
}

class Faculty extends College1
{
	String subject;
	Faculty(String cname,String subject)
	{
		super();
		this.subject=subject;
	}
	
	public void facultyDet()
	{
		System.out.println("College Name : "+cname);
		System.out.println("Subject : "+subject);
		System.out.println("--------------");
	}
}
public class Hierarchical {
public static void main(String[] args) {
	College1 c=new College1();
	c.collegeDet();
	Student s=new Student("MGIT", 101);
	s.studentDet();
	Faculty f=new Faculty("CBIT","Java");
	f.facultyDet();
	
}
}
