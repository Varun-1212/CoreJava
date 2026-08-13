package list_sorting;

import java.util.Comparator;

public class SortByPriceA implements Comparator<Biryani> {

	@Override
	public int compare(Biryani o1, Biryani o2) {
		if (o1.price>o2.price) {
			return +1;
		}
		else if(o1.price<o2.price)
		{
            return -1;
		}
		else
		{
			return 0;
		}
	}

}
