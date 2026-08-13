package inheritance;

public class Child extends Parent {
	
	//Child static method
	public static void hai()
	{
		System.out.println("hai from child static method");
	}
	
	//Child non static method
	public void hello()
	{
		System.out.println("hello from child non static method");
	}
	
	
	
	
public static void main(String[] args) {
	
	//for accessing static member of Parent
	demo();
	
	//for accessing non static member of Parent
	Parent p = new Parent(); 
	p.test();  
	
	//for accessing static member of Child
	hai();
	
	//for accessing non static member of Child
	Child c = new Child();
	c.hello();
	
	
	//using child object reference
	c.hai();
	c.hello();
	p.demo();
	p.test();
}
}