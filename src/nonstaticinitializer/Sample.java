package nonstaticinitializer;

public class Sample {

	{
		System.out.println("Mutiline Non Static initiallizer-1");
	}
	
	int a;
	{
		a=1;
	}
	int b;
	int c=20;
	
	public void demo()
	{
		System.out.println("from demo");
	}
	
	{
		System.out.println("Mutiline Non Static initiallizer-1");
	}
	
	Sample()
	{
		System.out.println("Constructor");
	}
	
	
	public static void main(String[] args) {
		Sample s1=new Sample();
		System.out.println();
		Sample s2=new Sample();
		
	}
}
