package encapsulation1;

public class Student {
	
	int sid;
	String sname;
	
	Student(int sid,String sname){
		this.sid=sid;
		this.sname=sname;
	}
	
	//method accepting student reference
	public void acceptStudent(Student s)
	{
		System.out.println(s.sid);
		System.out.println(s.sname);
	}
	
}
