package map;

import java.util.HashMap;

public class PrintKey {
	public static void main(String[] args) {
		HashMap<Integer,String>map= new HashMap<Integer, String>();
		map.put(1, "Nikhil");
		map.put(2, "Rahul");
		map.put(3, "Ashok");
		map.put(4, "Dipak");
		
		System.out.println(map.keySet());

		}

}
