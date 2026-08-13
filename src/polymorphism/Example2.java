package polymorphism;

class Parent
{
	public final void add()
	{
		System.out.println("method-1");
	}
	
}

class Child extends Parent
{
	public void add1()
	{
		System.out.println("method-2");
	}
}

public class Example2 {
public static void main(String[] args) {
	Parent p=new Child();
	p.add();
}
}

