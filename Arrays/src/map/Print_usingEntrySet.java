package map;

import java.util.HashMap;
import java.util.Map;

public class Print_usingEntrySet {
	public static void main(String[] args) {
		
	HashMap<Integer,String>map=new HashMap<Integer, String>();
	
	map.put(123, "Snehal");
	map.put(124, "Amruta");
	map.put(125, "Shubh");
	map.put(126, "Rakhi");
	
	for(Map.Entry<Integer,String> e :map.entrySet()) {
		System.out.println(e.getKey()+" "+e.getValue());
		
	}
	}
}
