package thiscallstatement;

public class Student
{
	int sid;
	
	Student()
	{
		System.out.println("hai");
		
	}
	Student(int sid)
	{
		this();
		this.sid=sid;
		System.out.println(sid);
	}
	public static void main(String[] args) {
		Student s = new Student(4);
	}
}
