package using_set;

import java.util.TreeSet;

public class Using_TreeSet {
public static void main(String[] args) {
	TreeSet<Integer> t=new TreeSet<Integer>();
	t.add(30);
	t.add(20);
	t.add(40);
	t.add(30);
	t.add(90);
	t.add(35);
	for(Integer ele : t)
	{
		System.out.println(ele);
	}
}
}