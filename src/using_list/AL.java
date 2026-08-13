package using_list;

import java.util.ArrayList;

public class AL {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add("Hi");
		a.add("Bye");
		a.add(0,"ABC");
		a.add(45);
		System.out.println(a);
	}
}
