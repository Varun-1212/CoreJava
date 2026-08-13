package list_sorting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class BiryaniDriver {
public static void main(String[] args) {
	ArrayList<Biryani> a=new ArrayList<Biryani>();
	a.add(new Biryani("Santosh Dhabha", 1500.00, 8));
	a.add(new Biryani("Parampara", 2500.00, 10));
	a.add(new Biryani("Ishtaa", 2000.00, 7));
	a.add(new Biryani("Santosh Dhabha", 1500.00, 8));
	a.add(new Biryani("Kshetra", 1800, 9));
	
	SortByPriceA s1=new SortByPriceA();
	SortByRatingsA s2=new SortByRatingsA();
	SortByRestaurantA s3=new SortByRestaurantA();
	
	Scanner sc=new Scanner(System.in);
	
	boolean flag=true;
	while(flag)
	{
		System.out.println("----------------------------------------------------------------------");
		System.out.println("Welcome to Zomato🙏🙏");
		System.out.println("Enter your Choice\n1.Sort by Price\n2.Sort by Ratings\n3.Sort by Restaurant\n4.Exit");
		int choice=sc.nextInt();
		switch (choice) {
		case 1:
			Collections.sort(a,s1);
			for (Biryani ele : a) {
				System.out.println(ele);
			}
			break;
		case 2:
			Collections.sort(a,s2);
			for (Biryani ele : a) {
				System.out.println(ele);
			}
			break;
		case 3:
			Collections.sort(a,s3);
			for (Biryani ele : a) {
				System.out.println(ele);
			}
			break;
		case 4:
			System.out.println("Thank you🙏");
			flag=false;
			break;
		
		default:
			System.out.println("Invalid Choice!");
			break;
		}
	}
	
}
}
