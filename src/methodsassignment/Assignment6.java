//method that takes a number and returns difference b/w sum of even and odd digits
package methodsassignment;

public class Assignment6 {

	public static void main(String[] args) {
		evensum(8354);

	}
    public static void evensum(int a) {
		
    int sum=0;
    int sum1=0;
    int rem;
    	while(a>0)
    	{
    		rem=a%10;
    		if(rem%2==0)
    		{
    		 sum=sum+rem;
    		}
    		else
    		{
    			sum1=sum1+rem;
    		}
    		a=a/10;
    	}
    	System.out.println(sum-sum1);
	}
}
