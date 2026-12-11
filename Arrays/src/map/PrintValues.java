package map;

import java.util.HashMap;

public class PrintValues {
	public static void main(String[] args) {
		HashMap<Integer,String> map=new HashMap<Integer, String>();
		map.put(11, "CSS");
		map.put(12, "Html");
		map.put(13, "Java");
		map.put(14, "Python");
		
		System.out.println(map.values());
		
		
	}

}
