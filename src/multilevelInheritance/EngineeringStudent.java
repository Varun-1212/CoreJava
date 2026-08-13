package multilevelInheritance;

public class EngineeringStudent extends Student {
String course;

EngineeringStudent(String name,int sid,String course){
	super(name,sid);
	this.course=course;
}

public void display()
{
	System.out.println(name);
	System.out.println(sid);
	System.out.println(course);
}
}
