package conditionalstatements;
import java.util.Scanner;
public class Switch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the day");
		String a=sc.nextLine();
		
				switch (a)
				{
				
				case "monday","Monday": System.out.println("Dosa");
					break;
					
				case "Tuesday","tuesday": System.out.println("Upma");
					break;
					
				case "wednesday","Wednesday" :System.out.println("Idli");
				   break;
				   
				case "thursday","Thursday": System.out.println("Puri");
				  break;
				  
				case "friday","Friday": System.out.println("Poha");
				break;
				
			case "saturday","Saturday":System.out.println("Wada");
			   break;
			   
			case "sunday","Sunday":System.out.println("Pongal");
			  break;
				  
				default :System.out.println("nothing");
				}
		// TODO Auto-generated method stub

	}

}
