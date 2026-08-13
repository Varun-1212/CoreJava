//to find sum of even no.s from 1 to 20
package loopsAssignment;

public class Assignment8 {

	public static void main(String[] args) {
		
		int sum=0;
		
		for(int i=1;i<=20;i++)
		{
			if(i%2==0)
			{
			  sum=sum+i;
			}
		}
		System.out.println(sum);
	}

}
