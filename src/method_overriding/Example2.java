package method_overriding;
class Person
{
	public void sing()
	{
		System.out.println("Person is singing");
	}
}

class Student extends Person
{
	@Override
	public void sing()
	{
		System.out.println("Song 1");
	}
}
class Employee extends Person
{
	@Override
	public void sing()
	{
		System.out.println("Song 2");
	}
}
public class Example2 {
public static void main(String[] args) {
	Person p1=new Student();
	Person p2=new Employee();
	p1.sing();
	p2.sing();
	
	
}
}
