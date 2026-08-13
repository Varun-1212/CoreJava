package using_list;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListMethods {
public static void main(String[] args) {
	
	ArrayList<Integer> a=new ArrayList<Integer>();
	
	a.add(10); //add(Object obj)
	a.add(20);
	a.add(30);
	a.add(40);
	a.add(50);
	
	ArrayList<Integer> b=new ArrayList();
	b.addAll(a); //addAll(Collection c)
	System.out.println(b);
	b.add(1,80); //add(int index, Object obj)
	System.out.println(b); 

	ArrayList<Integer> c=new ArrayList();
	c.add(40);
	c.add(80);
	c.add(120);
	c.addAll(1,a); //addAll(int index, Object obj)
	System.out.println(c);
	
}
}
