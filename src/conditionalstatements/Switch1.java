package conditionalstatements;
import java.util.Scanner;
public class Switch1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the month");
		String a=sc.nextLine();
		
				switch (a)
				{
				
				case "jan","Jan": System.out.println("Jan");
					
					
				case "feb","Feb": System.out.println("Feb");
					
					
				case "Mar","mar" :System.out.println("Mar");
				   
				   
				case "Apr","apr": System.out.println("Apr");
				
				  
				case "May","may": System.out.println("May");
				
				
			case "jun","Jun":System.out.println("Jun");
			   
			   
			case "July","july":System.out.println("July");
			
				  
				default :System.out.println("End");
				}
		// TODO Auto-generated method stub

	}
}