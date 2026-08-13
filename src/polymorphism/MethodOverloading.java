package polymorphism;

public class MethodOverloading {

	public static void product(int a,int b) {
		System.out.println(a*b);
	}
	
	public static void product(int a,double b) {
		System.out.println(a*b);
	}
	
	public static void product(double a,int b) {
		System.out.println(a*b);
	}
	
	public static void product(double a,double b) {
		System.out.println(a*b);
	}
	
	public static void main(String[] args) {
		product(2,3);
		product(2, 3.2);
		product(5.4,3);
		product(3.2,4.6);
	}
}
