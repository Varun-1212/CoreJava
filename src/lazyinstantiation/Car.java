package lazyinstantiation;

import java.util.Scanner;

public class Car {
Tyre t;

//helper method
public void createTyre() {
	Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Brand");
	String brand=sc.nextLine();
	if(t==null) {
		t=new Tyre(brand);
		System.out.println("Tyre got created");
		System.out.println(t.brand);
	}
	else {
		System.out.println("Tyre is already created");
	}
}
}
