package using_list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class TraversingList {
public static void main(String[] args) {
	ArrayList<Integer> a=new ArrayList<Integer>();
	a.add(10); 
	a.add(20);
	a.add(30);
	a.add(40);
	a.add(50);
	
	Iterator<Integer> i=a.iterator();
	
	while (i.hasNext())
	{
		System.out.println(i.next());
		
	}
	
	System.out.println("-----------------------");
	
	ListIterator<Integer> n=a.listIterator(a.size());
	
	while(n.hasPrevious())
	{
		Integer m=n.previous();
		if(m.equals(30))
		{
			n.remove();
		}
	}
	System.out.println(a);
	
	

}
}
