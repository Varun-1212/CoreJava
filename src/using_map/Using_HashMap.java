package using_map;

import java.util.HashMap;
import java.util.Map;

public class Using_HashMap {
	public static void main(String[] args) {
		Map<String, String> h=new HashMap<String, String>();
		h.put("AP", "Amaravathi");
		h.put("Telangana", "Hyderabad");
		h.put("Telangana", "Bhagyanagar");
		h.put("Karnataka", "Bengaluru");
		h.put("Tamilnadu", "Chennai");
		System.out.println(h);
		System.out.println(h.get("AP"));
		
	}

}
