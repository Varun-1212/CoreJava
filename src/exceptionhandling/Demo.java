package exceptionhandling;

public class Demo {
public static void main(String[] args) {
	System.out.println("Start");
	try
	{
		System.out.println(10/0);
	} 
	catch (Exception e)
	{
		System.out.println("Division not possible by Zero");
	}
	
	System.out.println("End");
}
}
