package using_set;

import java.util.Comparator;

public class SortByBrandDesOr implements Comparator<Product>{
	@Override
	public int compare(Product o1,Product o2)
	{
		return o2.brand.compareTo(o1.brand);
	}

}
