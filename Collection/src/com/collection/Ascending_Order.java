package com.collection;

import java.util.ArrayList;
import java.util.Collections;

public class Ascending_Order {
	public static void main(String[] args) {
		ArrayList<Integer> list =new ArrayList<Integer>();
		list.add(25);
		list.add(78);
		list.add(83);
		list.add(73);
		list.add(90);
	Collections.sort(list);
	System.out.println("Ascending Order : " + list );
	
		
	}

}
