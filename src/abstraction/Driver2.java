package abstraction;

abstract class Animal
{
	String name;  //go for abstract class when all sub classes have same variable type
	Animal(String name)
	{
		this.name=name;
	}
    public void eat()
	{
		System.out.println(name+" is Eating");
	}
    public abstract void sound();
}
class Dog extends Animal
{
	Dog(String name)
	{
		super(name);
	}
	
	@Override
	public void sound()
	{
	  System.out.println("Bow Bow...");
	}
}
public class Driver2 {
public static void main(String[] args) {
	Animal a1=new Dog("Tommy");
    System.out.println(a1.name);
    a1.eat();
    a1.sound();
}
}
