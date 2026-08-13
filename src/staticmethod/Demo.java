package staticmethod;

public class Demo {

	public static void main(String[] args) {
	
		Example.test();  //calling from other class with class name
		
		Example e = new Example(); //calling by creating an object
		e.test();
	}
}