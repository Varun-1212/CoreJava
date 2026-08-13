package list_sorting;

import java.util.ArrayList;
import java.util.Collections;

public class Program2 {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<Integer>();
		a.add(100);
		a.add(50);
		a.add(300);
		a.add(20);
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
	}

}
