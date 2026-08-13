package using_map;

import java.util.Comparator;

public class SortInDesc implements Comparator<Integer>{
	

	@Override
	public int compare(Integer o1, Integer o2) {
		return o2-o1;
	}
}