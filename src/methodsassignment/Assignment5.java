//method that takes a number and returns sum of its even digits
package methodsassignment;

public class Assignment5 {

	public static void main(String[] args) {
		evensum(124543);

	}
    public static void evensum(int a) {
		
    int sum=0;
    int rem;
    	while(a>0)
    	{
    		rem=a%10;
    		if(rem%2==0)
    		{
    		 sum=sum+rem;
    		}
    		a=a/10;
    	}
    	System.out.println(sum);
	}
}
