//method that returns count of even digits in a number
package methodsassignment;

public class Assignment7 {

	public static void main(String[] args) {
		evencount(2434);

	}
    public static void evencount(int a) {
		
    int count=0;
    int rem;
    	while(a>0)
    	{
    		rem=a%10;
    		if(rem%2==0)
    		{
    		 count++;
    		}
    		a=a/10;
    	}
    	System.out.println(count);
	}
}
