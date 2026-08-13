//Lazy Instantiation
package has_a_relationship;

import java.util.Scanner;

public class Student {
String name;
int sid;
Laptop l;

Student(String name,int sid)
{
	this.name=name;
	this.sid=sid;
}
//NSM to initialize dependent class
public void addLaptop()
{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter brand");
	l=new Laptop(sc.nextLine());
}

//to display details
public void details()
{
	System.out.println(name);
	System.out.println(sid);
	System.out.println(l.brand);
	System.out.println("-----------");
}
}
