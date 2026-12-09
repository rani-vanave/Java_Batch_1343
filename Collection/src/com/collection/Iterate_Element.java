package com.collection;

import java.util.ArrayList;

public class Iterate_Element {
	public static void main(String[] args) {
		ArrayList <Integer> list =new ArrayList<Integer>();
		list.add(39);
		list.add(78);
		list.add(56);
		list.add(89);
		
		for (int i  : list) {
			System.out.println(i);
			
		}
	}

}
