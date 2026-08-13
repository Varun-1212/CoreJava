//no.s from 1 to 100 divisible by 4 and not by 6
package loopsAssignment;

public class Assignment {

	public static void main(String[] args) {
		
		for(int i=1;i<=100;i++)
		{
			if((i%4==0)&&(i%6!=0))
			{
				System.out.println(i);
			}
		}

	}

}
