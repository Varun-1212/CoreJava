package polymorphism;
class Calculator
{
	public int add(int a,int b)
	{
		return a+b;
	}
	
	public void add()
	{
		System.out.println("Hi");
	}
}
public class Driver2 {
public static void main(String[] args) {
	Calculator c=new Calculator();
	System.out.println(c.add(3,4));
	c.add();
	
}
}
