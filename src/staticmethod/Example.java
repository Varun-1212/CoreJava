package staticmethod;

public class Example {
	public static void test() {
		System.out.println("hai from test");
	}
    public static void main(String[] args) {
		test(); //directly
		Example.test(); //with class name
		Example e = new Example(); //create object for example and call
		e.test();
	}
}