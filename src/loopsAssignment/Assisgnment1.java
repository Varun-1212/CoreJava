//for sum of digits in a value
package loopsAssignment;

public class Assisgnment1 {

	public static void main(String[] args) {
		int a=6204;
		int sum =0;
	    int rem;
	    do
	    {
	    	 rem=a%10;
	     a=a/10;
	     sum=sum+rem;
	    }
	    while(a>0);
	    System.out.println(sum);
		
	}

}
