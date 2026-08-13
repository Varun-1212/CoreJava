package list_sorting;

import java.util.Collections;
import java.util.LinkedList;

public class Program1 {
	public static void main(String[] args) {
		LinkedList l=new LinkedList();
		l.add(100);
		l.add('K');
		l.add(1.5);
		l.add(true);
		l.add("Java");
		System.out.println(l);
		Collections.reverse(l);
		System.out.println(l);
		Collections.shuffle(l);
		System.out.println(l);
		
	}

}
