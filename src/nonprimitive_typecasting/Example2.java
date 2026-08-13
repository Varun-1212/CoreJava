package nonprimitive_typecasting;
import java.util.Scanner;

class Zomato
{
	String name="Zomato";
}

class Pizza extends Zomato
{
	int price=200;
}
class Burger extends Zomato
{
	int price=150;
}
class Lassi extends Zomato
{
	int price=100;
}

public class Example2 {
	public static void orderFood(Zomato z)
	{
		if(z instanceof Pizza)
		{
			Pizza p=(Pizza)z;
			System.out.println("Appname : "+p.name);
			System.out.println("Price : "+p.price);
			System.out.println("Downcasted to Pizza\n---------------");
		}
		else if(z instanceof Burger)
		{
			Burger b=(Burger)z;
			System.out.println("Appname : "+b.name);
			System.out.println("Price : "+b.price);
			System.out.println("Downcasted to Burger\n---------------");
		}
		else
		{
			Lassi l=(Lassi)z;
			System.out.println("Appname : "+l.name);
			System.out.println("Price : "+l.price);
			System.out.println("Downcasted to Lassi\n---------------");
		}
					
	}
	public static void main(String[] args) {
		boolean flag=true;
		while(flag)
		{
		System.out.println("Welcome to Zomato🙏");
		System.out.println("Enter Choice\n1.Pizza\n2.Burger\n3.Lassi\n4.Exit");
		Scanner sc=new Scanner(System.in);
		int choice=sc.nextInt();
		
		
		
		switch (choice) {
		case 1: 
		{
			orderFood(new Pizza());
			break;
		}
		case 2:
		{
			orderFood(new Burger());
			break;
		}
		case 3:
		{
			orderFood(new Lassi());
			break;
		}
		case 4:
		{
			flag=false;
			System.out.println("Thank you🙏");
			break;
		}
		default:
		{
			System.out.println("Invalid Choice");
		}
		}
		
		}
	
	}

}
