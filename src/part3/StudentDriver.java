package part3;

class Student
{
	String name;
	int age;
	char gender;
	double salary;
	boolean havePassport;
	
	Student(String name,int age,char gender,double salary,boolean havePassport)
	{
		this.name=name;
		this.age=age;
		this.gender=gender;
		this.salary=salary;
		this.havePassport=havePassport;
	}
	
	@Override
	public String toString()
	{
		return "Name : "+name+"\nAge : "+age+"\nGender : "+gender
				+"\nSalary : "+salary+"\nHavepassport : "+havePassport
				+"\n-------------------------";
	}
	
	
}

public class StudentDriver {
public static void main(String[] args) {
	Student s1=new Student("Raju",21,'M',20000.25,false);
	System.out.println(s1);
	Student s2=new Student("Naveen",22, 'M', 25000.30, true);
	System.out.println(s2);	
	
}
}
