//print 1 to 100 skipping multiples of 4
package loopsAssignment;

public class Assignment9 {

	public static void main(String[] args) {
		
		for(int i=1; i<=100; i++)
		{
			if(i%4!=0)
			{
				System.out.println(i);
			}
		}
	}

}
