//given char is alphabet or not
package conditionalstatements;

import java.util.Scanner;
class conditional {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter a Character");
				char ch=sc.next().charAt(0);
		
		if ((ch >=65 && ch<=90)||(ch>=97&&ch<=122))
		{
		System.out.println("Alphabet");
		}
		else
		{
			System.out.println("Not Alphabet");
		}
		// TODO Auto-generated method stub

	}

}
