package DowhileLoop;

import java.util.Scanner;

public class Dowhile {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		int a=1;
		    do 
		    {
		    	if(a%4==0)
		    	{
			System.out.println(a);
		    	}
//		    	else
//		    	{
//		    	System.out.println("not multiple of 4");
//		    	a++;
//		    }
		    	a++;
		    }
		    while(a<=100);
     
}
}

