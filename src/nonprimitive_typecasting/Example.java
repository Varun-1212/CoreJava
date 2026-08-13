package nonprimitive_typecasting;

import java.util.Scanner;

class Food
{
	int a=10;
}
class Idli extends Food
{
	int price=30;
}
class Puri extends Food
{
	int price=50;
}
class Dosa extends Food
{
	int price=60;
}
public class Example {
	
	public static int addFood()
	{
		Scanner sc=new Scanner(System.in);
		
		Food f1=new Idli();
		Food f2=new Puri();
		Food f3=new Dosa();
		
		System.out.println("Enter choice");
		int choice=sc.nextInt();
		switch (choice)
		{
		case 1:
		Idli i=(Idli)f1;
		return i.price;
		
		case 2: 
		Puri p=(Puri)f2;
		return p.price;
		
		case 3: 
		Dosa d=(Dosa)f3;
		return d.price;
		
		default: return -1;
		}
		
	}
public static void main(String[] args) {
	
System.out.println(addFood());
}
}
