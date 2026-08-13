package practice;

abstract class AbstractCalci
{
	public abstract double add(int a,int b);
	public abstract double sub(int a,int b);
	public abstract double mul(int a,int b);
}

class Calci extends AbstractCalci
{
	@Override
	public double add(int a,int b) {
		return a+b;
	}
	
	@Override
	public double sub(int a,int b) {
		return a-b;
	}
	
	@Override
	public double mul(int a,int b) {
		return a*b;
	}
	
}

abstract class AbstractCalciVer1 extends AbstractCalci
{
	public abstract double power(int a,int b);
}

class Calciver1 extends AbstractCalciVer1
{
	public double power(int a,int b)
	{
		return Math.pow(a, b);
	}
//Drawback : every time we have to implement previous methods Solution: Interface
	@Override
	public double add(int a, int b) {
		
		return a+b;
	}

	@Override
	public double sub(int a, int b) {
		
		return a-b; 
	}

	@Override
	public double mul(int a, int b) {
		
		return a*b;
	}
}

abstract class AbstractCalciVer2 extends AbstractCalci
{
	public abstract double square(int a);
}

class CalciVer2 extends AbstractCalciVer2
{

	@Override
	public double square(int a) {
		
		return a*a;
	}
	
	//Drawback : every time we have to implement previous methods Solution: Interface
	@Override
	public double add(int a, int b) {
	
		return a+b;
	}

	@Override
	public double sub(int a, int b) {
		
		return a-b;
	}

	@Override
	public double mul(int a, int b) {
		
		return a*b;
	}
	
}


public class CalciDriver
{
	public static void main(String[] args) {
		AbstractCalci a1=new Calci();
		System.out.println(a1.add(2, 3));
		System.out.println(a1.sub(5, 3));
		System.out.println(a1.mul(4, 5));
		System.out.println();
		
		AbstractCalciVer1 a2=new Calciver1();
		System.out.println(a2.power(3,3));
		System.out.println(a2.add(1, 2));
		System.out.println();
		
		AbstractCalciVer2 a3=new CalciVer2();
		System.out.println(a3.square(2));
		System.out.println(a3.add(2, 3));
	}
}
