package polymorphism;

class Father
{
	public void m1()
	{
		System.out.println("From Father");
	}
}

class Son extends Father
{
	public void m1()
	{
		System.out.println("From Son");
	}
}

public class Driver {
public static void main(String[] args) {
	Father f=new Son();
	f.m1();
	
}
}
