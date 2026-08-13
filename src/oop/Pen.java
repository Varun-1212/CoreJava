package oop;

public class Pen {
	 static int id=10;
	int age;

	public static void main(String[] args) {
		Pen p=new Pen();
		p.id=2; //if one object changes static variable, the changes are reflected to other objects
		Pen p1=new Pen();
		System.out.println(p.id);
		System.out.println(p1.id);
		
	}

}
