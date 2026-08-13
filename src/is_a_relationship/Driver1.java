package is_a_relationship;

class Fruit {
	Fruit()
	{
		System.out.println("Fruit Constructor");
	}
	  
	  int count=100;
}

class Mango extends Fruit
{
	Mango()
	{
		System.out.println("Mango constructor");
	}
	String color="Yellow";
}
class Grapes extends Fruit
{
	
}
public class Driver1
{
	public static int a=1000;
	public static void main(String[] args) {
//		Mango m1=new Mango();
//		System.out.println(m1.count);
//		System.out.println(m1.color);
		
		Fruit f=new Mango();
		System.out.println(f instanceof Mango);
		
		
		

		
	
	}
}

