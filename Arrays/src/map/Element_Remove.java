package map;

import java.util.HashMap;

public class Element_Remove {
	public static void main(String[] args) {
		HashMap<Integer,String> map=new HashMap< Integer,String>();
		map.put(101, "Rani");
		map.put(102, "Ram");
		map.put(103, "Sneha");
		map.put(104, "Harsh");
		
		map.remove(104);
		System.out.println(map);
	}

}
