package palying_with_objects;

public class Person {
String name;
int age;
Person()
{
	
}
Person(String name,int age)
{
	this.name=name;
	this.age=age;
}

public static void view(Person p)
{
	System.out.println(p);
	System.out.println(p.name);
	System.out.println(p.age);
	System.out.println("---------");
}

public static void main(String[] args) {
	view(new Person());
	
	view(new Person("Dinesh",20));
	
	Person p1=new Person("Suresh",22);
	view(p1);
}
}
