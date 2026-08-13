package nonprimitive_typecasting;
class Fruit
{
	int a=10;
}
class Mango extends Fruit
{
	int b=20;
}
class Apple extends Fruit
{
	int c=30;
}
public class Driver2 {
public static void main(String[] args) {
	Fruit f=new Mango();
	Mango m=(Mango)f;
	System.out.println(f instanceof Mango);
	
}
}
