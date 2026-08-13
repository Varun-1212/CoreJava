package exceptionhandling;

import java.io.FileReader;

public class CheckedException {
	
public static void main(String[] args) {
	System.out.println("start");
	try {  //if we don't use try catch block we get Compile Time Error
		FileReader f=new FileReader("");
	} catch (Exception e) {
		e.printStackTrace();
	}
	System.out.println("end");
	
}
}
