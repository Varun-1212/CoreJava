package using_set;

import java.util.Comparator;

public class SortByRatingsDesOr implements Comparator<Product> {

	@Override
	public int compare(Product o1, Product o2) {
		return o2.ratings-o1.ratings;
	}
}
