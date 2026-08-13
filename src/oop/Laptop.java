package oop;

public class Laptop {
int price;
String brand;
int size;
Laptop()
{
	System.out.println("Hi");
}

Laptop(int price)
{
	this();
	this.price=price;
}
Laptop(int price,String brand)
{
	this(price);
	this.brand=brand;
}
Laptop(int price,String brand,int size)
{
	this(price,brand);
	this.size=size;
}
public void display()
{
	System.out.println(price);
	System.out.println(brand);
	System.out.println(size);
	System.out.println("-----------");
}
}
