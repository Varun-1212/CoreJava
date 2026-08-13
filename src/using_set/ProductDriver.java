package using_set;

import java.util.TreeSet;

public class ProductDriver {
public static void main(String[] args) {
	Product p1=new Product("Vivo", 3);
	Product p2=new Product("Realme", 4);
	Product p3=new Product("Oneplus", 2);
	Product p4=new Product("Samsung", 5);
	
	SortByRatingsAscOr s1=new SortByRatingsAscOr();
	SortByBrandAscOr s2=new SortByBrandAscOr();
	SortByRatingsDesOr s3=new SortByRatingsDesOr();
	SortByBrandDesOr s4=new SortByBrandDesOr();
	
	TreeSet<Product> t=new TreeSet(s1);
	t.add(p1);
	t.add(p2);
	t.add(p3);
	t.add(p4);
	
	for(Product ele : t)
	{
		System.out.println(ele);
	}
}
}