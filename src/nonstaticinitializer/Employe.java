package nonstaticinitializer;

public class Employe
{
	//single line initializer
	int sal=2000;
	
	//constructor
	Employe()
	{
		System.out.println("hello");
	}
	//IIB-1  multi line initializer
	{
		System.out.println(sal);
		System.out.println("from IIB-1");
	}
	//IIB-2
	{
		System.out.println("from IIB-2");
	}
}
