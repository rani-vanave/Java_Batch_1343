package map;

import java.util.HashMap;

public class Exist_Key {
	public static void main(String[] args) {
		HashMap<Integer,String> map=new HashMap<Integer, String>();
		map.put(102, "Nick");
		map.put(101, "Ranu");
		
		System.out.println(map.containsKey(102));
	}

}
