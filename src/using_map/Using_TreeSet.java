package using_map;

import java.util.TreeMap;

public class Using_TreeSet {
	public static void main(String[] args) {
		
		TreeMap<Integer, String> t1=new TreeMap<Integer, String>();
		t1.put(1, "Sandeep");
		t1.put(2, "Karthik");
		t1.put(4, "Arya");
		t1.put(3, "Sandeep");
		
		//natural sorting
		System.out.println(t1);
		
		//descending order
		SortInDesc s=new SortInDesc();
		TreeMap<Integer, String> t2=new TreeMap<Integer, String>(s);
		t2.put(1, "Sandeep");
		t2.put(2, "Karthik");
		t2.put(4, "Arya");
		t2.put(3, "Sandeep");
		System.out.println(t2);
	}

}
