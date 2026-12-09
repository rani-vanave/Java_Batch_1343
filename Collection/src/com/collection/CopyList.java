package com.collection;

import java.util.ArrayList;
;

public class CopyList {
	public static void main(String[] args) {
		ArrayList<Integer>list1=new ArrayList<Integer>();
		list1.add(10);
		list1.add(49);
		list1.add(67);
		list1.add(24);
		
		
		ArrayList<Integer> list2=new ArrayList<Integer>(list1);
		
		System.out.println("First List : "+ list1);
		System.out.println("Second List : " + list2);
		
	}

}
