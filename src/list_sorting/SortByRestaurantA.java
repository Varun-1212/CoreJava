package list_sorting;

import java.util.Comparator;

public class SortByRestaurantA implements Comparator<Biryani> {

	@Override
	public int compare(Biryani o1, Biryani o2) {
		return o1.restaurant.compareTo(o2.restaurant);
	}

}
