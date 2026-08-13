package method_overriding;
class A
{
	public static final void m1()
	{
		System.out.println("Hii");
	}
}
final class B extends A
{

}
public class Sample {
public static void main(String[] args) {
	B.m1();
}
}
