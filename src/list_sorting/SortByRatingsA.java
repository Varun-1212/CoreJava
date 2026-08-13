package list_sorting;

import java.util.Comparator;

public class SortByRatingsA implements Comparator<Biryani> {

	@Override
	public int compare(Biryani o1, Biryani o2) {
		return o1.ratings-o2.ratings;
	}

}
