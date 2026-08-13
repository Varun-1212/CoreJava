package using_set;

import java.util.Comparator;

//Sorting in Ascending Order
public class SortByRatingsAscOr implements Comparator<Product> {

	@Override
	public int compare(Product o1, Product o2) {
		return o1.ratings-o2.ratings;
	}

}
