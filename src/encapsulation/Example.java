package encapsulation;

import java.util.Scanner;

public class Example {
	private int age;
	
	public void setAge(int age)
	{
		this.age=age;
	}
	
	public int getAge()
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter pin");
		int pin=sc.nextInt();
		if(pin==1234)
		{
		 return age;
		}
		else {
		return -1;
		}
	}			
	
}

