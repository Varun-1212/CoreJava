package method_overriding;
class Father
{
	public void bike()
	{
		System.out.println("Father's Bike");
	}
}

class Son extends Father
{
	@Override
	public void bike()
	{
		System.out.println("Son's Bike");
	}
}

public class Example {
	public static void main(String[] args) {
		Father f=new Son();
		f.bike();
		
	}

}
