package abstraction;

interface Gadget
{
   void color();
}

interface Electronic
{
	void material();
}

class Phone
{
	public void weight()
	{
		System.out.println("Hi");
	}
}

class Oneplus extends Phone implements Gadget,Electronic
{

	@Override
	public void color() {
		System.out.println("Black");
		
	}

	@Override
	public void material() {
		System.out.println("Plastic");
		
	}
	
	@Override
	public void weight()
	{
		System.out.println("500g");
	}
	
	
	
}
public class Driver1 {
	public static void main(String[] args) {
		Gadget g1=new Oneplus();
		g1.color();
		Electronic e1=new Oneplus();
		e1.material();
		Phone p1=new Oneplus();
		p1.weight();
	}

}
