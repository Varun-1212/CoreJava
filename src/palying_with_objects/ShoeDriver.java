package palying_with_objects;

import java.util.Scanner;

public class ShoeDriver {
	public static Shoe createobject()
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter brand");
		String brand=sc.nextLine();
		
		System.out.println("Enter size");
		int size=sc.nextInt();
		
		System.out.println("Enter price");
		double price=sc.nextDouble();
		
		Shoe s=new Shoe(brand,size,price);
		return s;
		
	}
public static void main(String[] args) {
	Shoe s1=createobject();
	s1.print();
	Shoe s2=createobject();
	s2.print();
	Shoe s3=createobject();
	s3.print();
	
}
}
