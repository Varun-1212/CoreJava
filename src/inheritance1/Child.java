package inheritance1;

public class Child extends Parent{

	static {
		System.out.println("Child is loaded");
	}
	
	public static void hello() {
		System.out.println("From Child hello");
	}

}
