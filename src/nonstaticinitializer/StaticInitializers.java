package nonstaticinitializer;

public class StaticInitializers {
	static 
	{
		System.out.println("Static Multi Line Initializer-1");
		
	}
	
	
	static int a;
	static int b=3; //Single Line static Initializer
	
	public static void pen()
	{
		System.out.println("from pen");
	
	}
	
	static
	{
		System.out.println("Static Multi Line Initializer-2");
	}
	
	
	public static void main(String[] args) {
		System.out.println("from main");
	
		
	}
}
