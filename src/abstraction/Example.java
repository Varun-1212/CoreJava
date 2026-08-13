package abstraction;

abstract class Calculator
{
	public abstract void add(int a,int b);
	public abstract void sub(int a,int b);
	public abstract void mul(int a,int b);
	public abstract void div(int a,int b);
	
}

class CalculatorImpl extends Calculator
{
	public void add(int a,int b)
	{
		System.out.println("The Addition of two no's is : "+(a+b));
	}
	public void sub(int a,int b)
	{
		System.out.println("The Substraction of two no's is : "+(a-b));
	}
	public void mul(int a,int b)
	{
		System.out.println("The Multiplication of two no's is : "+(a*b));
	}
	public void div(int a,int b)
	{
		System.out.println("The Division of two no's is : "+(a/b));
	}
}

public class Example {
public static void main(String[] args) {
	Calculator c=new CalculatorImpl();
	c.add(10, 20);
	c.sub(10, 50);
	c.mul(2, 5);
	c.div(10, 2);
}
}
