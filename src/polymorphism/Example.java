package polymorphism;

public class Example {

	//static method
	public static void print()
	{
		System.out.println("Method-1");
	}
	
	//non static method
	public void print(int a)
	{
		System.out.println("Method-2");
	}
	
	//private method
	private static void print(double a)
	{
		System.out.println("Method-3");
	}
	
	//Final method
	public final static void print(int a,double b)
	{
		System.out.println("Method-4");
	}
	
	//change in return type
	public static int print(double a,int b)
	{
		System.out.println("Method-5");
		return 120;
	}
	
	public static void main(String[] args) {
		print();
		Example e=new Example();
		e.print(12);
		print(10.21);
		print(12,2.2);
		print(2.2,12);
	}
}
