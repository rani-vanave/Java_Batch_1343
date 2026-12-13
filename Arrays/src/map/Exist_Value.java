package map;

import java.util.HashMap;

public class Exist_Value {
	public static void main(String[] args) {
		HashMap<Integer,String> map= new HashMap<Integer, String>();
		map.put(111, "Sonu");
		map.put(222, "Monu");
		System.out.println(map.containsValue("raj"));
		
		
		
	}

}
