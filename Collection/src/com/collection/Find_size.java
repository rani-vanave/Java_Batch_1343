package com.collection;

import java.util.ArrayList;

public class Find_size {
	public static void main(String[] args) {
		ArrayList<Integer> list =new ArrayList<Integer>();
		list.add(8);
		list.add(15);
		list.add(62);
		list.add(50);
		list.add(34);
		
		System.out.println("Size : " + list.size());
		
		System.out.println("First Element : " +list.getFirst());
		System.out.println("Last Element : " + list.get(list.size()-1));
	}

}
