package using_list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Using_LinkedList {
	public static void main(String[] args) {
		LinkedList<Integer> l=new LinkedList<Integer>();
		l.add(100);
		l.add(300);
		l.add(50);
		l.add(80);
		l.add(250);
		System.out.println(l);
		System.out.println(l.getFirst());
		System.out.println(l.getLast());
		l.addFirst(900);
		System.out.println(l);
		l.remove();
		System.out.println(l);
		l.push(800);
		System.out.println(l);
	
	}

}
