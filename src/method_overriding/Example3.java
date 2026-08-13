package method_overriding;

import java.util.Scanner;

class Shape
{
	Scanner sc=new Scanner(System.in);
	public double area()
	{
		return 0.0;
	}
}

class Rectangle extends Shape
{
	@Override
	public double area()
	{
		System.out.println("Enter length");
		double l=sc.nextInt();
		System.out.println("Enter Breadth");
		double b=sc.nextInt();
//		System.out.println("Area of Rectangle is : "+l*b);
		return l*b;
	}
}

class Triangle extends Shape
{
	@Override
	public double area()
	{
		
		System.out.println("Enter Base");
		double b=sc.nextInt();
		System.out.println("Enter Height");
		double h=sc.nextInt();
//		System.out.println("Area of Triangle is : "+0.5*(b*h));
		return 0.5*b*h;
	}
}
public class Example3 {
public static void main(String[] args) {
	Shape s1=new Rectangle();
	Shape s2=new Triangle();
	System.out.println(s2.area());
}
}
