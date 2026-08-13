package constructoroverloading;

public class Demo {
	int a=10;
	
	Demo()
	{
		
	}
	
	public void hi()
	{
		int a=100;
		System.out.println(this.a);
	}
	
	public static void main(String[] args) {
		Demo d1=new Demo();
		d1.hi();
	}

}
