package using_set;

import java.util.Comparator;

//Sorting in Acending Order
public class SortByBrandAscOr implements Comparator<Product> {

	@Override
	public int compare(Product o1,Product o2)
	{
		return o1.brand.compareTo(o2.brand);
	}

}
