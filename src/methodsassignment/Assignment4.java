package methodsassignment;

import java.util.Scanner;

public class Assignment4 {

	public static void main(String[] args) {
		
		even();

	}
    public static void even() {
    	    Scanner sc=new Scanner(System.in);
    	    		
    	    System.out.println("enter n value");
		int n=sc.nextInt();
		
		for(int a=1;a<=n;a++)
		{
		if(a%2==0)
		{
			System.out.println(a);
		}
	}
}
}