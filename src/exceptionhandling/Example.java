package exceptionhandling;

public class Example {
	int b=50;
public static void main(String[] args) {
	int a[]= {10,20,30};
	Example e1=null;
	System.out.println("start");
	try 
	{
	System.out.println(10/0);	
	System.out.println(a[5]);
	System.out.println(e1.b);
		
	} 
	catch (Exception e)
	{
		e.printStackTrace();
	}
	
	System.out.println("end");
	
}
}
